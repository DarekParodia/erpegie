import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

// WAZNE INFO !!!
// ta klasa jeszcze nie jest nigdzie uzywana poniewaz to jeszcze jest prototyp
// bedzie ona odpowiedzialna za zapisywania stanu gry do pliku i na odwrót

public class I_FileManager {
    // bedzie to klasa dostepna dla kazdego teamu, tutaj bedzie ogarniete //
    // zapisywanie gry, wczytywanie, odczytywanie dialogow i innych uzytecznych //
    // zrobone już jest czytanie dialogów z plików

    String nazwaAktywnegoSwiata = "";// !Przy kreacji świota dostajemy lub ładujemy cos z tego
    // oraz przy tworzeniu świat /nowy save to tworzy sie puste pliki bazowe w
    // folderze świata
    ArrayList<FileReader> readers = new ArrayList<>();
    private File folder = new File("dialogi");
    private File[] listOfFolders = folder.listFiles();

    ArrayList<String> npcName = new ArrayList<>();
    ArrayList<String> fileName = new ArrayList<>();

    ArrayList<String> wszystkieSwiaty = new ArrayList<>();

    I_FileManager() {

        try {
            for (File zapisaneSwiaty : new File("zapis").listFiles()) {
                wszystkieSwiaty.add(String.valueOf(zapisaneSwiaty));
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            for (File folder : listOfFolders) {
                if (folder.isDirectory()) {
                    npcName.add(folder.getName());
                    File filesInFolder = new File("dialogi/" + folder.getName());
                    File[] listOfFiles = filesInFolder.listFiles();
                    for (File file2 : listOfFiles) {
                        if (file2.isFile()) {
                            fileName.add(file2.getName());
                        }
                    }
                }
            }

        } catch (Exception e) {
            // TODO: handle exception
        }
    }

    // FileReader reader = new FileReader("dialogi/" + NpcName + "/" + fileName);
    public ArrayList getResponse(String NpcName, String fileName) {/// to bedzie brało z listy dany dialog
        ArrayList<String> fullResponse = new ArrayList<>();
        if (!(this.fileName.contains(fileName)) || !(this.npcName.contains(NpcName))) {
            // return "Ni mo tego";
        } else {
            try (BufferedReader reader = new BufferedReader(
                    new FileReader("dialogi/" + NpcName + "/" + fileName))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    fullResponse.add(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return fullResponse;
    }

    public void saveToFile(String worldName, String data) {// zapisanie istejeącej gry
        //
        // ObjectOutputStream
        // https://examples.javacodegeeks.com/java-development/core-java/io/fileoutputstream/how-to-write-an-object-to-file-in-java/

        // https://examples.javacodegeeks.com/java-development/core-java/io/file/how-to-read-an-object-from-file-in-java/

        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("zapis/" + worldName + "/player.txt"));
            writer.write(data);
            writer.flush();
            writer.close();
            // File f = new File("zapis");//

        } catch (Exception e) {
            System.out.println(e.getMessage());
            // TODO: handle exception
        }
    }

    public void mess() {
        // j osie nie znom na twoich tych wyświtelaniach
        System.out.println("Taki swiat juz istnieje - wybierz inna nazwa ");
    }

    public void stworzNowySwiat(String nazwaSwiata) {

        try {

            File newDirectory = new File("zapis/" + nazwaSwiata);

            if (newDirectory.exists()) {
                mess();
            }
            boolean isDirectoryCreated = newDirectory.mkdir();

            if (isDirectoryCreated) {

                BufferedWriter playerInfoWrite = new BufferedWriter(
                        new FileWriter("zapis/" + nazwaSwiata + "/player.txt"));

                playerInfoWrite.write("No INFO about player;\n Idxze zagroc polecam");
                playerInfoWrite.close();
                wszystkieSwiaty.add("zapis/" + nazwaSwiata);
            }
        } catch (Exception e) {
            // TODO: handle exception
        }
        // samo nazwa to sie dopisuje numerek
        // if (true) {// !!jeśli w zapis jest juz taki folder to dodaj date czy cosik
        // // już jset taki folder
        // System.out.println("juz jset taki swiat");
        // } else {
        // System.out.println("ni mo takiego jesszce");
        // }
    }

}

class prog {
    public static void main(String[] args) {
        I_FileManager fileManager = new I_FileManager(); // creates the list
        // ArrayList<String> test = new ArrayList<>(fileManager.getResponse("TwojaMama",
        // "Quest1.txt"));// tak sie bierrze cały dialog
        // for (String string : args) {
        // fileManager.nazwaAktywnegoSwiata = "nazwaSwiata";
        //
        // fileManager.saveToFile("TEST", "Jo ni wim jak to chcesz zaimpolentowac
        // Komil"); - zapis do pliku
        // fileManager.stworzNowySwiat("so");
        // fileManager.stworzNowySwiat("qawaws");
    }
}
