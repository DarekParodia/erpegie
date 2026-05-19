import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class I_prog {
	public static I_logger logger = new I_logger();
	private static PrintStream errorPrintStream;
	public static I_main main;
	private static String saveDir = "zapis";

	private static void startGame(int delay) {
		long startTime = System.currentTimeMillis();
		long lastTime = 0;
		while (System.currentTimeMillis() - startTime < delay) { // odczekaj chwile zanim sie wlaczy aby wyswietlic info
			if (((System.currentTimeMillis() - startTime) / 100) % 5 == 0
					&& lastTime != ((System.currentTimeMillis() - startTime) / 100)) {
				System.out.print(".");
				lastTime = ((System.currentTimeMillis() - startTime) / 100);
			}
		}

		// write all errors into a file
		String filename = "logs/errors/error_" + logger.getFormatedTime() + ".txt";
		File errlog = new File(filename);

		try {
			errlog.getParentFile().mkdirs();
			errlog.createNewFile();
			errorPrintStream = new PrintStream(new FileOutputStream(errlog, true));
			System.setErr(errorPrintStream);
		} catch (Exception e) {
			logger.error("COSIK NIE HEJ Z ERROREM DO PLIKU: " + e.getMessage());
			System.setErr(null);
		}

		main = new I_main();
	}

	static public void main(String[] args) {
		System.out.println(
				"Gra wymaga konsoli o wymiarach 207x50 znakow oraz obslugi znakow ansii !!! UWAGA NA MIGAJACE SWIATLA!");
		// add shutdown hook to clear console after ctrl+c
		Runtime.getRuntime().addShutdownHook(new Thread() {
			public void run() {
				logger.log("Ctrl+C pressed or window closed, exiting... num of threads: " + Thread.activeCount());

				// pause all active threads
				Thread[] threads = new Thread[Thread.activeCount()];
				Thread.enumerate(threads);
				for (Thread thread1 : threads) {
					if (thread1 != null && thread1 != Thread.currentThread()) {
						thread1.interrupt();
						thread1.stop();
						// totally delete this tread from existence
						thread1 = null;
					}
				}
				System.gc();
				logger.log("All threads stopped, exiting...");

				try {
					I_interfejs.setCursorStatic(0, 0);
					I_interfejs.clearTerminal();
					I_interfejs.showCursor();
					I_interfejs.setCursorStatic(0, 0);
					System.out.println("\033[mZapsuje... (troche to zajmie, cierpliwosci)");
					saveGame();
				} catch (Exception e) {
					logger.error("Error saving game: " + e.getMessage());
				}
				wyjdzzgry();
			}
		});

		startGame(100);
	}

	public static void saveGame() {
		if (main.isFirstRun()) // jesli gra sie nie zaczela to nie ma sensu zapisywac
			return;

		logger.log("Saving game...");

		String saveGameName = main.getSaveGameName();
		String saveGameDir = saveDir + "/" + saveGameName;

		// check if save directory exists
		File saveDirFile = new File(saveGameDir);
		if (!saveDirFile.exists()) {
			saveDirFile.mkdirs();
		} else {
			// delete old save files otherwise
			File[] files = saveDirFile.listFiles();
			for (File file : files) {
				file.delete();
			}
		}

		// save map
		ObjectOutputStream oos = null;
		try {
			oos = new ObjectOutputStream(new FileOutputStream(saveGameDir + "/map.ser"));
			oos.writeObject(main.mapa);
		} catch (Exception e) {
			e.printStackTrace();
		}
		try { // osobny try catch jakby pierwszy sie wywalil
			oos.flush();
			oos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// save player
		try {
			oos = new ObjectOutputStream(new FileOutputStream(saveGameDir + "/player.ser"));
			oos.writeObject(main.player);
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			oos.flush();
			oos.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// create info file to indicate that save was successful
		File saveFile = new File(saveGameDir + "/info.txt");
		try {
			saveFile.createNewFile();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// append data to info file
		try {
			PrintStream ps = new PrintStream(new FileOutputStream(saveFile, true));
			ps.println("Save game: " + saveGameName);
			ps.println("Date: " + System.currentTimeMillis());
			ps.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

		logger.log("Game saved.");
	}

	public static boolean loadGame(String saveGameName) {
		logger.log("Loading game...");

		String saveGameDir = getSaveDir(saveGameName);

		if (saveGameDir == null) {
			logger.error("Save game not found.");
			return false;
		}

		// load map
		ObjectInputStream ois = null;
		try {
			ois = new ObjectInputStream(new FileInputStream(saveGameDir + "/map.ser"));
			main.mapa = (III_Mapa) ois.readObject();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			ois.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		// load player
		try {
			ois = new ObjectInputStream(new FileInputStream(saveGameDir + "/player.ser"));
			main.player = (II_gracz) ois.readObject();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			ois.close();
		} catch (IOException e) {
			e.printStackTrace();
		}

		logger.log("Game loaded.");
		return true;
	}

	public static boolean loadLastestGame() {
		String[] saves = getSaves();
		long[] saveTimes = new long[saves.length];

		// get save times
		for (int i = 0; i < saves.length; i++) {
			saveTimes[i] = getSaveTime(saves[i]);
		}

		// sort saves by time (bombelkowe)
		for (int i = 0; i < saveTimes.length; i++) {
			for (int j = i + 1; j < saveTimes.length; j++) {
				if (saveTimes[i] < saveTimes[j]) {
					long temp = saveTimes[i];
					saveTimes[i] = saveTimes[j];
					saveTimes[j] = temp;

					String tempSave = saves[i];
					saves[i] = saves[j];
					saves[j] = tempSave;
				}
			}
		}

		return loadGame(saves[0]);
	}

	public static long getSaveTime(String saveName) {
		File saveDirFile = new File(saveDir);
		File[] files = saveDirFile.listFiles();

		if (files != null) {
			for (File file : files) { // przejdz przez kazde pliki w folderze zapisu
				if (file.isDirectory()) {
					File infoFile = new File(file.getPath(), "info.txt");

					if (infoFile.exists()) {
						try {
							FileInputStream fis = new FileInputStream(infoFile);
							Scanner scanner = new Scanner(fis);
							String currentSaveName = scanner.nextLine().split(": ")[1].trim();

							if (currentSaveName.equals(saveName)) {
								String date = scanner.nextLine().split(": ")[1].trim();
								scanner.close();
								fis.close();
								return Long.parseLong(date);
							}
							scanner.close();
							fis.close();
						} catch (Exception e) {
							logger.error("Error reading info file: " + e.getMessage());
						}
					}
				}
			}
		}

		return 0; // return 0 if no matching saveName is found
	}

	public static String getSaveDir(String saveName) {
		File saveDirFile = new File(saveDir);
		File[] files = saveDirFile.listFiles();

		if (files != null) {
			for (File file : files) { // przejdz przez kazde pliki w folderze zapisu
				if (file.isDirectory()) {
					File infoFile = new File(file.getPath(), "info.txt");

					if (infoFile.exists()) {
						try {
							FileInputStream fis = new FileInputStream(infoFile);
							Scanner scanner = new Scanner(fis);
							String currentSaveName = scanner.nextLine().split(": ")[1].trim();

							if (currentSaveName.equals(saveName)) {
								return file.getPath(); // jesli znaleziono zapis to zwroc sciezke do folderu
							}
							scanner.close();
							fis.close();
						} catch (Exception e) {
							logger.error("Error reading info file: " + e.getMessage());
						}
					}
				}
			}
		}

		return null; // return null if no matching saveName is found
	}

	public static String[] getSaves() {
		File saveDirFile = new File(saveDir);
		File[] files = saveDirFile.listFiles();
		List<String> saves = new ArrayList<>();

		if (files != null) {
			for (File file : files) { // przejdz przez kazde pliki w folderze zapisu
				if (file.isDirectory()) {
					File infoFile = new File(file.getPath(), "info.txt");

					if (infoFile.exists()) {
						try {
							FileInputStream fis = new FileInputStream(infoFile);
							Scanner scanner = new Scanner(fis);
							String saveName = scanner.nextLine().split(": ")[1].trim();
							saves.add(saveName);
							scanner.close();
							fis.close();
						} catch (Exception e) {
							logger.error("Error reading info file: " + e.getMessage());
						}
					}
				}
			}
		}

		return saves.toArray(new String[0]);
	}

	public static void wyjdzzgry() {
		logger.log("Exiting game...");
		main.inter.resetScreen();
		main.inter.animRender(true, 4000);
		I_interfejs.setCursorStatic(0, 0);
		I_interfejs.clearTerminal();
		I_interfejs.showCursor();
		I_interfejs.setCursorStatic(0, 0);
		System.out.println("\033[mDzieki za gre!");
	}

}