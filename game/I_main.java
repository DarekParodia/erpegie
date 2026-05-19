
// // TODO: Dialogi mandzio wojna secesyjna itp / DONE
// TODO: odczyt zapis plikow (naicks na dialogi)
// // TODO: komenda dla przemka do wyswietlania itemow / DONE
// TODO: wyswietlanie legendy mapy
// // TODO: naprawda generatora postaci (6 punktow jeden do odrzucenie, nie mozna kilka razy do tej samej zdolnosci)/DONE
// TODO: wyswietlanie ekwipunku
// TODO: zgranie sie z generatorami zeby naprawic mape
// TODO: zmiana dialogow           
// // TODO: walka
// TODO: 3D raytracing dlss i fsr
// powodzenia macius

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// implementuja serializable zeby moc zapisac gre
public class I_main implements Serializable {
	String rasa;
	private boolean dialogMode = false;
	private boolean walkaOn;
	private int width = 207, height = 50;
	public I_interfejs inter;
	private I_menu menu;
	public I_userInput userInputter;
	public int tura;
	private String textForInput = "> ";
	private String textForMessage = "> ";
	private int inputX = 2, inputY = height - 2;
	private int maxMessages = 30;
	private String[] userInput = new String[maxMessages];
	private int boundX = 80;
	private boolean pressedEnter = false;
	public boolean canEnter = false;
	public boolean canWait = false;
	private String enterString;
	private boolean animateTyping = true;
	private boolean firstRun = true;
	public final char ExecStart = 0x02;
	public final char ExecEnd = 0x03;
	public final char AttributeStart = 0x04;
	public final char AttributeEnd = 0x05;
	public IV_S_Zweihandler miecz1 = new IV_S_Zweihandler();
	public IV_S_Glavo miecz = new IV_S_Glavo();
	public IV_Pochodnia pochodnia = new IV_Pochodnia();
	public IV_Kamien kam = new IV_Kamien();

	// statystyki
	private final int statisticsFrameHeight = 11;
	private final int statisticsFrameWidth = 76;
	private boolean showFPS = true;
	private int guiIndex = 0; // 0 = normalne gui, 1 = ekwipunek, 2 = walka
	private int totalFrames = 0;

	// mapa
	private final int mapHeight = 37;
	private final int mapWidth = mapHeight * 2 + 1;

	private final int workingAreaWidth = width - statisticsFrameWidth - 2;
	private final int workingAreaHeight = inputY - 1;
	private final int workingAreaCenterX = workingAreaWidth / 2;
	private final int workingAreaCenterY = workingAreaHeight / 2;

	private String saveGameName = "savegame";
	private boolean usingSave = false;

	private static final ArrayList<I_e_walkaevent> walkaevents = new ArrayList<I_e_walkaevent>();
	private static final ArrayList<I_e_dialogevent> dialogevents = new ArrayList<I_e_dialogevent>();

	public final ArrayList<I_animation> animations = new ArrayList<I_animation>();
	private final ArrayList<I_message> messages = new ArrayList<I_message>();
	private ArrayList<I_message> gui_messages = new ArrayList<I_message>();
	private ArrayList<I_message> oldMessages = new ArrayList<I_message>();
	private ArrayList<I_message> gui_oldMessages = new ArrayList<I_message>();
	private ArrayList<Runnable[]> messagesToPrint = new ArrayList<Runnable[]>();

	private String gameover = " __ __ ______ __ __ ______ ________ ______ ______\r\n" + //
			"\t_______ __ __ __\r\n" + //
			"\t| \\ / \\ / \\ | \\ | \\| \\| \\ / \\ / \\ | \\| \\ / \\| \\\r\n" + //
			"\t| $$ / $$| $$$$$$\\| $$\\ | $$ \\$$$$$$| $$$$$$$$| $$$$$$\\ | $$$$$$\\|\r\n" + //
			"\t$$$$$$$\\\\$$\\ / $$| $$\r\n" + //
			"\t| $$/ $$ | $$ | $$| $$$\\| $$ | $$ | $$__ | $$ \\$$ | $$ __\\$$| $$__| $$ \\$$\\/\r\n" + //
			"\t$$ | $$\r\n" + //
			"\t| $$ $$ | $$ | $$| $$$$\\ $$ | $$ | $$ \\ | $$ | $$| \\| $$ $$ \\$$ $$ | $$\r\n" + //
			"\t| $$$$$\\ | $$ | $$| $$\\$$ $$ | $$ | $$$$$ | $$ __ | $$ \\$$$$| $$$$$$$\\ \\$$$$\r\n" + //
			"\t\\$$\r\n" + //
			"\t| $$ \\$$\\ | $$__/ $$| $$ \\$$$$ _| $$_ | $$_____ | $$__/ \\ | $$__| $$| $$ | $$\r\n" + //
			"\t| $$ __\r\n" + //
			"\t| $$ \\$$\\ \\$$ $$| $$ \\$$$| $$ \\| $$ \\ \\$$ $$ \\$$ $$| $$ | $$ | $$ | \\\r\n" + //
			"\t\\$$ \\$$ \\$$$$$$ \\$$ \\$$ \\$$$$$$ \\$$$$$$$$ \\$$$$$$ \\$$$$$$ \\$$ \\$$ \\$$ \\$$\r\n" + //
			"\t__ __ __ __ __\r\n" + //
			"\t| \\ | \\ | \\ | \\ | \\\r\n" + //
			"\t____| $$ ________ \\$$ ______ | $$ __ \\$$ ________ ______ ______ ______ ______\r\n" + //
			"\t_______ \\$$ ______\r\n" + //
			"\t/ $$| \\| \\ / \\ | $$ / \\| \\ | \\| \\ / \\ / \\ | \\ | \\ | \\ / \\\r\n" + //
			"\t| $$$$$$$ \\$$$$$$$$| $$| $$$$$$\\| $$_/ $$| $$ \\$$$$$$$$ \\$$$$$$\\ | $$$$$$\\|\r\n" + //
			"\t$$$$$$\\ \\$$$$$$\\| $$$$$$$\\| $$| $$$$$$\\\r\n" + //
			"\t| $$ | $$ / $$ | $$| $$ $$| $$ $$ | $$ / $$ / $$ | $$ | $$| $$ \\$$/ $$| $$ |\r\n" + //
			"\t$$| $$| $$ $$\r\n" + //
			"\t| $$__| $$ / $$$$_ | $$| $$$$$$$$| $$$$$$\\ | $$ / $$$$_| $$$$$$$ | $$__| $$|\r\n" + //
			"\t$$ | $$$$$$$| $$ | $$| $$| $$$$$$$$\r\n" + //
			"\t\\$$ $$| $$ \\| $$ \\$$ \\| $$ \\$$\\| $$ | $$ \\\\$$ $$ \\$$ $$| $$ \\$$ $$| $$ | $$|\r\n" + //
			"\t$$ \\$$ \\\r\n" + //
			"\t\\$$$$$$$ \\$$$$$$$$ \\$$ \\$$$$$$$ \\$$ \\$$ \\$$ \\$$$$$$$$ \\$$$$$$$ _\\$$$$$$$ \\$$\r\n" + //
			"\t\\$$$$$$$ \\$$ \\$$ \\$$ \\$$$$$$$\r\n" + //
			"\t| \\__| $$\r\n" + //
			"\t\\$$ $$\r\n" + //
			"\t\\$$$$$$ ";

	// animacja kasztelana w walce
	private String kasztelan_str = "\r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                             ?h$$$$$$$$$$$q<                            \r\n" + //
			"                           <q$$C:       iZ$$0l                          \r\n" + //
			"                       \"U$$d+             +d0l                          \r\n" + //
			"                      v$$a[    1#z'       +d0l                          \r\n" + //
			"                    r$$W(                 +d0l           -b$$X`         \r\n" + //
			"                    r@j                   +d$$U\"         -bL;/8$Bf      \r\n" + //
			"                    r$$W(                   [aU\"       >wm>    xBf      \r\n" + //
			"                      v$$a[                 [aU\"       >w$$L;  xBf      \r\n" + //
			"                       \"U$$d+             +d$$U\"         -b$$$$$Bf      \r\n" + //
			"                         l0d+             +d0l             {*$$n        \r\n" + //
			"                         l0d+             +d0l             {*X`         \r\n" + //
			"                         l0$$Zi    x$$$$$$q<               {*X`         \r\n" + //
			" ]a$$$$$8/                 <q$$$$$$$$$$$$$q<             -b$$X`         \r\n" + //
			" ]aJ,  n8/             \"U$$$$Zi         iZ$$$$U\"         -bL;           \r\n" + //
			" ]aJ,fB$$$$$$$$$QI  r$$$$a[                 [aU\"       >w$$L;           \r\n" + //
			" ]a$$$$$8/    _b$$$$$@j                     [a$$v    IQ$$m>             \r\n" + //
			"              _b$$$$u                         (W$$r^Y$$b_               \r\n" + //
			"                }oY^                            j@$&|                   \r\n" + //
			"              _bQI                              j@$&|                   \r\n" + //
			"            >m$$QI                                u&|                   \r\n" + //
			"            >mw>                                  u&|                   \r\n" + //
			"          ;L$$w>                                  u&|                   \r\n" + //
			"          ;Lb-                                     ^Yo}                 \r\n" + //
			"        `X*{                                       ^Yo}                 \r\n" + //
			"        `X*{                                         IQb_               \r\n" + //
			"        `X*{                                         IQb_               \r\n" + //
			"       n8/                                           IQ$$m>             \r\n" + //
			"       n8/                                             >wm>             \r\n" + //
			"       n8/                                             >wm>             \r\n" + //
			"     fB$8/                                             >wm>             \r\n" + //
			"     fBx                                                 -bL;           \r\n";

	private String kasztelan_str2 = "																	   \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                                                                        \r\n" + //
			"                             ?h$$$$$$$$$$$q<                            \r\n" + //
			"                           <q$$C:       iZ$$0l                          \r\n" + //
			"                       \"U$$d+             +d0l                          \r\n" + //
			"                      v$$a[    1#z'       +d0l                          \r\n" + //
			"                    r$$W(                 +d0l       IQ$$$$$$X`         \r\n" + //
			"                    r@j                   +d$$U\"     IQb_  {*X`         \r\n" + //
			"                    r$$W(                   [aU\"     IQb_  {*$$n        \r\n" + //
			"                      v$$a[                 [aU\"     IQ$$$$$$$$n        \r\n" + //
			"                       \"U$$d+             +d$$U\"       >wm>             \r\n" + //
			"                         l0d+             +d0l         >wm>             \r\n" + //
			"                         l0d+             +d0l       IQ$$m>             \r\n" + //
			"                         l0$$Zi    x$$$$$$q<         IQb_               \r\n" + //
			"                           <q$$$$$$$$$$$$$q<         IQb_               \r\n" + //
			"                       \"U$$$$Zi         iZ$$$$U\"     IQb_               \r\n" + //
			"                    r$$$$a[                 [aU\"   ^Y$$b_               \r\n" + //
			" ]a$$c.           |&$@j                     [a$$v u$$o}                 \r\n" + //
			"$Ol)M$$$$$$$$$$$$$$$u                         (W$$$&|                   \r\n" + //
			"$Ol  fBx        }oY^                            j@$&|                   \r\n" + //
			" ]a$$c.       _bQI                              j@$&|                   \r\n" + //
			"            >m$$QI                                u&|                   \r\n" + //
			"            >mw>                                  u&|                   \r\n" + //
			"          ;L$$w>                                  u&|                   \r\n" + //
			"          ;Lb-                                     ^Yo}                 \r\n" + //
			"        `X*{                                       ^Yo}                 \r\n" + //
			"        `X*{                                         IQb_               \r\n" + //
			"        `X*{                                         IQb_               \r\n" + //
			"       n8/                                           IQ$$m>             \r\n" + //
			"       n8/                                             >wm>             \r\n" + //
			"       n8/                                             >wm>             \r\n" + //
			"     fB$8/                                             >wm>             ";

	private int kasztel_animation_time = 1000;
	private int kasztel_animation_time_current = 0;
	private boolean kasztel_anim_frame = false;

	// animacja kasztelana na minimapie
	private String kasztelan_map = "%";
	private String kasztelan_map2 = "/";
	private boolean kasztel_map_anim_toggle = false;

	public II_gracz player = new II_gracz();

	private boolean waitingForInput = false;
	private int maxAnimationFPS = 60;
	private final int typingSpeed = 60;
	private final int mapAnimationFPS = 2;
	private double deltaTime = 0;
	private double animationFPS = 0;
	private long animationIndex = 0;

	public III_Mapa mapa;

	private HashMap StringMap = new HashMap<String, String>();
	private HashMap UpdateMap = new HashMap<String, Runnable>();

	private III_DynamiczneLiczby random = new III_DynamiczneLiczby();

	private I_asset3D asset3d;

	I_dialog dialog = new I_dialog(this, "./dialogi/Mandzio/Intro.txt");
	public I_dialog dialogKwater = new I_dialog(this, "./dialogi/KwaterMistrz/Intro.txt");
	// I_dialog dialog = new I_dialog(this, "./dialogi/Mandzio/Intro_kopia.txt");

	IV_Ekwipunek ekwi = new IV_Ekwipunek();
	I_Scene scene;

	int updateCounter = 0;
	Thread updateThread = null;

	public I_main(boolean testingMode) {
		if (testingMode)
			return;
		this.inter = new I_interfejs(width, height);
		this.menu = new I_menu(inter, this);
		this.userInputter = new I_userInput(this);
		this.enterString = inter.Red + "Nacisnij enter aby kontynuowac!";
		inter.hideCursor();
		// inter.clearScreen();
		this.player.nameSet("Gracz");
		if (menu.mainMenu() == 4)
			return;

		this.player.hpSet(20);
		this.player.maxhpSet(20);

		if (!usingSave) { // jesli nie wczytano gry to zacznij od nowa
			this.addTypingAnimation(this.userInputter.getRozmowca(), this.dialog.getLine());

			boolean generated = false;
			while (!generated) {
				try {
					generated = true;
					this.mapa = new III_Mapa(mapWidth, mapHeight, this);
					break;
				} catch (Exception e) {
					generated = false;
					I_prog.logger.error("Couldn't generate map: " + e.getMessage());
					continue;
				}
			}

			// set date
			this.mapa.getDaylight().setHour(12);
			this.mapa.getDaylight().setMinute(53);
			this.mapa.getDaylight().setSecond(30);
			this.mapa.getDaylight().setDay(23);
			this.mapa.getDaylight().setMonth(11);
			this.mapa.getDaylight().setYear(2077);
			// this.mapa.getWeather().rain();
		}
		this.updateHashMaps();

		scene = new I_Scene(inter, mapWidth, inter.getHeight() - 1, this.width - mapWidth - 1, 1);
		scene.setCamPos(new I_Vertex3D(0, 0, 0));

		inter.setText(0, 0, "Loading assets...");
		inter.render();
		I_assets.load();

		I_prog.logger.log("Gra ruszyla");

		Thread mainThread = new Thread(() -> {// main game thread
			while (true) {
				updateThread = new Thread(() -> {
					updateCounter++;
					I_prog.logger.log("Update: " + updateCounter);
					if (V_QuestInitializer.getCurrentQuest() != null)
						V_QuestInitializer.getCurrentQuest().checkConditions();
					this.update();
					if (V_QuestInitializer.getCurrentQuest() != null)
						V_QuestInitializer.getCurrentQuest().checkConditions();
				});
				updateThread.start();
				while (!waitingForInput)
					this.delay(1);
				this.render();
				if (V_QuestInitializer.getCurrentQuest() != null)
					V_QuestInitializer.getCurrentQuest().checkConditions();
				if (this.messagesToPrint.size() > 0 && !this.firstRun) {
					for (Runnable r : this.messagesToPrint.get(0)) {
						r.run();
					}
					this.messagesToPrint.remove(0);
				}

				firstRun = false;

				while (waitingForInput) {
					double startTime = System.currentTimeMillis();
					if (!this.pressedEnter) // jesli jest napis nacisnij enter to wykonoj animacje
						this.animate();
					else {
						clearForInput();
						renderForInput();
						inter.render(false);
						this.canWait = true;
						while (waitingForInput) {
							this.delay(100);
						}
					}
					int timeout = (1000 / maxAnimationFPS) - (int) (System.currentTimeMillis() - startTime);
					this.delay(timeout < 0 ? 0 : timeout);
					double endTime = System.currentTimeMillis();
					this.deltaTime = endTime - startTime;
					this.animationFPS = 1000 / this.deltaTime;
				}
				updateThread = null;
			}
		});
		mainThread.start();

	}

	public void clearForInput() {
		for (int i = 0; i < new String(this.player.nameGet() + textForInput + enterString).length(); i++)
			inter.setText(inputX + i,
					inputY, " ");
	}

	private void renderForInput() {
		inter.setText(inputX, inputY, inter.Gold + this.player.nameGet() + inter.White + textForInput);
	}

	private void start() {
		while (true) {

		}
	}

	public I_main() {
		this(false);
	}

	private void render() {
		System.gc();
		trimMessages();

		if (guiIndex == 0)
			drawMessages();
		else
			drawGuiMessages();

		inter.drawFrame();

		this.renderGui();

		inter.animRender(true, 4000);
	}

	private long lastMapTime = 0;

	public void renderGui() {
		switch (this.guiIndex) {
			case 0:
				this.normalGui();
				break;
			case 1:
				this.eqGui();
				break;
			case 2:
				this.walkaGui();
				break;
			case 3:
				this.rozejrzyjGui();
				break;
			default:

				break;
		}
	}

	public void animate() {
		// if (this.player.hpGet() <= 0) {
		// this.inter.clearTerminal();
		// System.out.println("Przegrales! Koniec gry!");
		// System.out.println(":(");
		// // System.out.println(this.gameover);
		// Runtime.getRuntime().exit(0);
		// this.waitingForInput = true;
		// return;
		// }

		this.renderGui();

		// animacje
		if (this.animations.size() > 0) {
			I_animation animation = this.animations.get(0);
			if (animation.hasEnded()) {
				this.animations.remove(animation);
				if (this.dialog.hasNextLine()) {
					this.addTypingAnimation(this.userInputter.getRozmowca(),
							this.dialog.getLine());
					if (updateThread.isAlive()) {
						updateThread.interrupt();
					}
				} else {
					if (!updateThread.isAlive()) {
						updateThread.start();
					}
				}
			} else {
				animation.run();
			}
			if (!checkAnimationsTyping(animations))
				this.canEnter = true;
			animation = null;
		}

		inter.setCursor(2, 2);
		if (canEnter)
			inter.setText(inputX, inputY, this.enterString);

		inter.render(false);
		animationIndex++;

	}

	private void normalGui() {
		if (this.asset3d == null) {
			if (this.lastMapTime + (1000 / this.mapAnimationFPS) < System.currentTimeMillis()) {
				this.lastMapTime = System.currentTimeMillis();
				// mapa.animateMap();
				this.drawMap();
			}
			this.drawStatistics();
		} else {
			this.draw3D();
		}
	}

	private void rozejrzyjGui() {
		this.drawRozejrzyj();
	}

	private void eqGui() {
		this.drawEkwipunek();
		// this.draw3D();
	}

	private void walkaGui() {
		drawStatistics();
		drawWalka();

		// this.draw3D();
	}

	private void drawRozejrzyj() {
		// get active map area and render it in 3d
		int x = 0;
		int y = 0;
		int xMax = this.width - 1;
		int yMax = this.height - 1;

		ArrayList<ArrayList<III_MapTile>> map = this.mapa.getActiveMap();

		int mapWidth = map.get(0).size();
		int mapHeight = map.size();

		I_Scene scene = new I_Scene(inter, xMax, yMax, x, y);
		float disScale = 3;
		float heightOffset = 0;
		int playerarea = 3;
		int margin = 1;
		float scale = 0.2f;

		int playerx = mapWidth / 2, playery = mapHeight / 2;

		// add object from map to scene
		for (int i = 0; i < mapWidth; i++) {
			for (int j = 0; j < mapHeight; j++) {
				// skip tiles around player
				if ((i > playerx - playerarea && i < playerx + playerarea)
						&& (j > playery - playerarea && j < playery + playerarea))
					continue;

				// skip tiles outside of screen (nie ma sensu rysowania czegos dalekiego)
				// if (i < margin || i > mapWidth - margin || j < margin || j > mapHeight -
				// margin)
				// continue;

				try {
					III_MapTile tile = map.get(i).get(j);
					if (tile.getStructure() instanceof IV_Tree) {
						I_asset3D asset = I_assets.getTREE();
						I_Object3d obj = new I_Object3d(asset,
								new I_Vertex3D((i - mapHeight / 2) * disScale, heightOffset,
										(j - mapWidth / 2) * disScale),
								new I_Vertex3D(0, 0, 0),
								new I_Vertex3D(scale, scale, scale));
						scene.addObject(obj);
					} else if (tile.getStructure() instanceof IV_House) {
						I_asset3D asset = I_assets.getHOUSE();
						I_Object3d obj = new I_Object3d(asset,
								new I_Vertex3D((i - mapHeight / 2) * disScale, heightOffset,
										(j - mapWidth / 2) * disScale),
								new I_Vertex3D(0, 0, 0),
								new I_Vertex3D(scale, scale, scale));
						scene.addObject(obj);
					} else if (tile.getEntity() instanceof II_npc_Kasztelan) {
						I_asset3D asset = I_assets.getKASZTELAN();
						I_Object3d obj = new I_Object3d(asset,
								new I_Vertex3D((i - mapHeight / 2) * disScale, heightOffset,
										(j - mapWidth / 2) * disScale),
								new I_Vertex3D(0, 0, 0),
								new I_Vertex3D(scale, scale, scale));
						scene.addObject(obj);
					} else if (tile.getStructure() instanceof IV_Lamp) {
						I_asset3D asset = I_assets.getLAMPA();
						I_Object3d obj = new I_Object3d(asset,
								new I_Vertex3D((i - mapHeight / 2) * disScale, heightOffset,
										(j - mapWidth / 2) * disScale),
								new I_Vertex3D(0, 0, 0),
								new I_Vertex3D(scale, scale, scale));
						scene.addObject(obj);
					}
				} catch (Exception e) {
					// I_prog.logger.error("Error while rendering 3d map: " + e.getMessage());
				}
			}
		}

		// setup camera
		scene.setCamRot(new I_Vertex3D(0, 0, 0));
		scene.setCamPos(new I_Vertex3D(0, 0, 0));
		scene.calculateCamDistance();

		final int animTime = 8000;
		float rotation = -30;

		boolean dir = true;
		boolean pause = false;

		inter.render();
		inter.setText(30, 30,
				"jesli to czytasz to znaczy ze masz za slaby komputer na 3d :PPPP (renderowanie zajmie wieki wiec lepiej juz wyjdz z tej gry, no chyba ze chce ci sie czekac...)");
		inter.render();

		// render scene
		long startTime = System.currentTimeMillis();
		long lastTime = System.currentTimeMillis();
		float timeDelta = 0;
		I_prog.logger.log("Rendering 3d map...");
		while (System.currentTimeMillis() - startTime < animTime) {
			scene.render();
			inter.render();

			timeDelta = System.currentTimeMillis() - lastTime;
			lastTime = System.currentTimeMillis();

			if (!pause)
				rotation += ((timeDelta / animTime) * 360) * 2 * (dir ? 1 : -1);
			scene.setCamRot(new I_Vertex3D(0, (float) Math.toRadians(rotation), 0));

			if (System.currentTimeMillis() - startTime > animTime / 2)
				dir = false;

			if (System.currentTimeMillis() - startTime > animTime / 2 - 500
					&& System.currentTimeMillis() - startTime < animTime / 2 + 500)
				pause = true;
			else
				pause = false;
		}
		this.setGuiIndex(0);
	}

	// draw messages
	public void drawMessages() {
		for (int i = 0; i < this.oldMessages.size(); i++) {
			this.oldMessages.get(i).render(i, true);
		}
		for (int i = 0; i < this.messages.size(); i++) {
			this.messages.get(i).render(i);
		}
		this.oldMessages = this.messages;
	}

	public void clearMessages() {
		for (int i = 0; i < this.messages.size(); i++) {
			this.messages.get(i).render(i, true);
		}
	}

	public void drawSingleMessage(int index) {
		this.messages.get(index).render(index);
	}

	// gui messages

	public void drawGuiMessages() {
		// check if gui_oldMessages and gui_messages are empty

		for (int i = 0; i < this.gui_oldMessages.size(); i++) {
			this.gui_oldMessages.get(i).render(i, true);
		}
		for (int i = 0; i < this.gui_messages.size(); i++) {
			this.gui_messages.get(i).render(i);
		}
		this.gui_oldMessages = this.gui_messages;
	}

	public void clearGuiMessages() {
		for (int i = 0; i < this.gui_messages.size(); i++) {
			this.gui_messages.get(i).render(i, true);
		}
	}

	public void drawSingleGuiMessage(int index) {
		this.gui_messages.get(index).render(index);
	}

	// draw statistics
	private void drawStatistics() {
		int x = this.width - statisticsFrameWidth - 1;
		int y = this.height - statisticsFrameHeight - 1;
		int xMax = this.width - 1;
		int yMax = this.height - 1;
		int offsetx = x + 3;

		inter.drawFrame(x, y, xMax,
				yMax);
		inter.setText(offsetx, y + 2, inter.Gold + this.player.nameGet() + ":        ");

		inter.setText(offsetx, y + 3, inter.LightGreen +
				"HP: " + inter.LightRed + this.player.hpGet() + "/" + this.player.maxhpGet());
		inter.setText(offsetx, y + 4, inter.LightBlue +
				"Intelligence: " + inter.LightRed + this.player.intelligenceGet());
		inter.setText(offsetx, y + 5, inter.LightBlue +
				"Strength: " + inter.LightRed + this.player.strengthGet());
		inter.setText(offsetx, y + 6, inter.LightBlue +
				"Vigor: " + inter.LightRed + this.player.vigorGet());
		inter.setText(offsetx, y + 7, inter.LightBlue +
				"Agility: " + inter.LightRed + this.player.agilityGet());
		inter.setText(offsetx, y + 8, inter.LightBlue +
				"Skill: " + inter.LightRed + this.player.skillGet());
		inter.setText(offsetx, y + 9, inter.LightBlue +
				"LVL: " + inter.LightRed + this.player.lvlGet());
		if (V_QuestInitializer.getCurrentQuest() != null) {
			inter.setText(offsetx + 20, y + 2,
					I_colors.Color.MediumSlateBlue.getString() + "Quest: " + inter.ResetColors +
							V_QuestInitializer.getCurrentQuest().getName());
			inter.setText(offsetx + 20, y + 4, I_colors.Color.MediumSlateBlue.getString() +
					"Opis" + ": " + inter.ResetColors +
					V_QuestInitializer.getCurrentQuest().getDescription());
			inter.setText(offsetx + 20, y + 5, I_colors.Color.MediumSlateBlue.getString() +
					V_QuestInitializer.getCurrentQuest().getConditions().get(0).getName() + ": " + inter.ResetColors +
					+V_QuestInitializer.getCurrentQuest().getConditions().get(0).getValue() + "/"
					+ V_QuestInitializer.getCurrentQuest().getConditions().get(0).getMaxValue());
		}

		// statystyki przeciwnika
		if (this.isWalka() && this.userInputter.getEnemy() != null) {
			II_entity enemy = this.userInputter.getEnemy();

			int offsetx2 = x + 59;
			inter.setText(offsetx2, y + 2, inter.Gold + "Przeciwnik:        ");
			inter.setText(offsetx2, y + 3, inter.LightGreen +
					"HP: " + inter.LightRed + enemy.hpGet() + "/" + enemy.maxhpGet());
			// inter.setText(offsetx2, y + 4, inter.LightBlue +
			// "Intelligence: " + inter.LightRed + enemy.intelligenceGet());
			// inter.setText(offsetx2, y + 5, inter.LightBlue +
			// "Strength: " + inter.LightRed + enemy.strengthGet());
			// inter.setText(offsetx2, y + 6, inter.LightBlue +
			// "Vigor: " + inter.LightRed + enemy.vigorGet());
			// inter.setText(offsetx2, y + 7, inter.LightBlue +
			// "Agility: " + inter.LightRed + enemy.agilityGet());
			// inter.setText(offsetx2, y + 8, inter.LightBlue +
			// "Skill: " + inter.LightRed + enemy.skillGet());
			// inter.setText(offsetx2, y + 9, inter.LightBlue +
			// "LVL: " + inter.LightRed + enemy.lvlGet());
		}
		// DO DEBUGOWANIA
		inter.setText(offsetx, y + 4, "X: " + inter.LightBlue + this.player.xGet());
		inter.setText(offsetx, y + 5, "Y: " + inter.LightGreen + this.player.yGet());
		if (this.showFPS) {
			inter.setText(offsetx, y + 6, "FPS: ");
			inter.setText(offsetx, y + 6, "FPS: " + inter.Cyan + String.format("%.2f",
					this.animationFPS));
		}

		// draw date
		int[] date = this.mapa.getDaylight().getFullDateTimeAsArray();
		String dateStr = getNiceInt(date[2]) + "-" + getNiceInt(date[1]) + "-" + getNiceInt(date[0]) + " "
				+ getNiceInt(date[3]) + ":" + getNiceInt(date[4]) + ":" + getNiceInt(date[5]);
		// inter.setText(xMax - (xMax - x) / 2 - dateStr.length() / 2, y,
		// inter.rainbow(dateStr, (int) animationIndex / 5));

		inter.setText(xMax - (xMax - x) / 2 - dateStr.length() / 2, y, I_colors.Color.Cyan.getString() + dateStr);
	}

	private float rotation = 0;

	private void draw3D() {
		int x = this.width - this.mapWidth - 2;
		int y = 0;
		int xMax = this.width - 1;
		int yMax = this.height - 1;

		scene.camera.setPos(new I_Vertex3D(34, -10, 10));
		scene.getFirstObject().setRot(new I_Vertex3D(0, rotation / 2, (float) Math.toRadians(0 + rotation / 4)));

		inter.drawFrame(x, y, xMax, yMax);
		scene.render();
		inter.render(true, x, y, xMax - x, yMax - y);

		rotation += 0.0015 * deltaTime;
	}

	private void drawMap() {// rysuje mape
		int x = this.width - this.mapWidth - 2;
		int y = 0;
		int xMax = x + this.mapWidth - 1 + 2;
		int yMax = y + this.mapHeight - 1 + 2;
		ArrayList<ArrayList<III_MapTile>> map = this.mapa.getActiveMap();
		inter.drawFrame(x, y, xMax, yMax);
		for (int mapX = map.size(); mapX > 0; mapX--) {
			for (int mapY = 0; mapY < map.get(0).size(); mapY++) {
				III_MapTile tile = map.get(mapX - 1).get(mapY);
				String symbol = tile.getStructure().mapSymbol + "";
				I_colors.Color color = I_colors.Color.Blue;
				color.setColor(tile.getStructure().color.get(0));
				if (mapX == (int) map.size() / 2 && mapY == (int) map.get(0).size() / 2)
					symbol = inter.sumAnsiStyleCodes(color.getString(), inter.inverted) +
							symbol;
				else
					symbol = color.getString() + symbol;
				inter.setText(x + mapY + 1, y + mapHeight - mapX + 1, symbol);
			}
		}
		for (int mapX = map.size(); mapX > 0; mapX--) {
			for (int mapY = 0; mapY < map.get(0).size(); mapY++) {
				III_MapTile tile = map.get(mapX - 1).get(mapY);
				String symbol = tile.getStructure().mapSymbol + "";
				I_colors.Color color = I_colors.Color.Blue;
				color.setColor(tile.getStructure().color.get(0));
				if (tile.getEntity() != null) {
					symbol = tile.getEntity().mapSymbol + "";
					// animacja kasztelana na minimapie
					if (tile.getEntity().mapSymbol == '%') {

						// na toggle
						kasztel_map_anim_toggle = !kasztel_map_anim_toggle;

						if (kasztel_map_anim_toggle) {
							symbol = kasztelan_map;
						} else {
							symbol = kasztelan_map2;
						}
					}

					try {
						color = tile.getEntity().color.get(0);
					} catch (Exception e) {
						// I_prog.logger.log("nie ma koloru");
					}
				}

				if (mapX == (int) map.size() / 2 && mapY == (int) map.get(0).size() / 2)
					symbol = inter.sumAnsiStyleCodes(color.getString(), inter.inverted) +
							symbol;
				else
					symbol = color.getString() + symbol;
				inter.setText(x + mapY + 1, y + mapHeight - mapX + 1, symbol);
			}
		}
	}

	public void drawEkwipunek() {
		this.clearWorkingArea();

		this.setTextCenter(2, "Ekwipunek ");
		this.player.eq.dodajPrzedmiot(this.kam);
		this.player.eq.dodajPrzedmiot(this.miecz);
		// this.player.eq.dodajPrzedmiot(this.miecz1);
		// this.player.eq.dodajPrzedmiot(this.buty);
		this.player.eq.dodajPrzedmiot(this.pochodnia);
		List eq = this.player.eq.wyswietlPrzedmioty();

		int o;
		int p;

		int currentItemIndex = 0;
		for (int i = 1; i < 100; i += 10) {// rysowanie gridu
			for (int n = 5; n < 25; n += 5) {
				inter.drawFrame(i, n, i + 10, n + 5, I_colors.Color.LightBlue);

				// jesli mo przedmiot to rysuj go parowe
				if (currentItemIndex < eq.size()) {

					String result = eq.get(currentItemIndex).toString();
					result = result.substring(3);

					int atIndex = result.indexOf('@');
					if (atIndex != -1) {
						result = result.substring(0, atIndex);
					}
					inter.setText(i + 1, n + 1, result);
					inter.setText(i + 1, n + 2, "Sloty: " + this.kam.sloty);
					inter.setText(i + 1, n + 3, "Cena: " + this.kam.price);
					// inter.setText(i + 1, n + 3, "Waga: " + this.kam.waga);

					currentItemIndex++;
				}
			}
		}
	}

	// ta metoda jest przypisana do FPS i jest wywolywana kilka razy na sekunde
	private void drawWalka() {// komenda "/showwalka"
		int offset = 0;
		if (!checkAnimationsTyping(animations))
			this.clearWorkingArea();
		this.clearMapArea();
		int y = 20;
		int x = 0;
		this.setTextCenter(y, inter.rainbow("WALKA!", offset));
		offset += 1 * deltaTime / 50;
		y += 4;
		this.setTextCenter(y, "- Przyjmij cios");
		y += 2;
		this.setTextCenter(y, "- Uniknij");
		y += 2;
		this.setTextCenter(y, "- Uniknij w lewo" + "		" + "- Uniknij w prawo");
		y += 2;
		this.setTextCenter(y, "- Atakuj");
		y += 2;
		this.setTextCenter(y, "- Atakuj od gory" + "         " + "- Atakuj od dolu ");

		// TAM GGDZIE MAPA przeciwnik
		int mapx = this.width - this.mapWidth - 2;
		int mapy = 0;
		int xMax = mapx + this.mapWidth - 1 + 2;
		int yMax = mapy + this.mapHeight - 1 + 2;

		kasztel_animation_time_current += deltaTime;
		if (kasztel_animation_time_current >= kasztel_animation_time) {
			kasztel_animation_time_current = 0;
			kasztel_anim_frame = !kasztel_anim_frame;
		}
		inter.setText(mapx + 1, mapy + 1, mapWidth, mapHeight, kasztel_anim_frame ? kasztelan_str : kasztelan_str2,
				true);

		this.drawGuiMessages();

		// if (!walkaOn) {

		// this.startWalka();
		// }
		// ramka
		inter.drawFrame(mapx, mapy, xMax, yMax, I_colors.Color.Red);
		inter.render(false);
	}

	public void validateWalka() {
		if (!this.isWalka())
			return;

		if (player.hpGet() <= 0) {
			this.stopWalka();
			this.userInputter.addRozmowcaMessage("Haha, To ja wygralem ten pojedynek!");
			I_prog.logger.log("Gracz przegral walke!");
			player.hpSet(1);
			this.waitingForInput = true;
			this.walkaEventLose();
			return;
		} else if (userInputter.getEnemy().hpGet() <= 0) {
			this.stopWalka();
			this.userInputter.addRozmowcaMessage("Brawo! Wygrales!");
			I_prog.logger.log("Gracz wygral walke!");
			this.waitingForInput = true;
			this.walkaEventWin();
			return;

		}
	}

	public void startWalka() {
		I_prog.logger.log("starting walka");
		I_prog.main.setGuiIndex(2); // przelacz gui na walka
	}

	public void stopWalka() {
		I_prog.logger.log("stopping walka");
		I_prog.main.setGuiIndex(0); // przelacz gui na normal
	}

	private void update() {// aktualizacja mapy
		// II_npc_Kasztelan.mapSymbol
		// if (this.dialog.hasNextLine())
		// this.addTypingAnimation(this.userInputter.getRozmowca(),
		// this.dialog.getLine());
		this.mapa.mapTick();
		validateWalka();
		this.handleUserInput();
		validateWalka();
		userRound();
		validateWalka();
	}

	private void updateHashMaps() { // to jest po to ze jak w dialogu sa jakies zmienne (np %playername%) to sie
									// podmieniaja na aktualne wartosci
		this.StringMap = new HashMap<String, String>();
		this.UpdateMap = new HashMap<String, Runnable>();

		// zmienne
		this.StringMap.put("playername", this.player.nameGet());
		this.StringMap.put("playerx", this.player.xGet() + "");
		this.StringMap.put("playery", this.player.yGet() + "");
		this.StringMap.put("playermaxhp", this.player.maxhpGet() + "");
		this.StringMap.put("playerhp", this.player.hpGet() + "");

		// funkcje
		this.UpdateMap.put("playername", new Thread(() -> {
			String name = this.getUserInput();
			if (name == null || name.trim().isEmpty()) {
				name = "Bezimienny";
			}
			this.setUsername(name);
		}));
		this.UpdateMap.put("kreatorpostaci", new Thread(() -> {
			this.characterCreator();
		}));
		this.UpdateMap.put("quest", new Thread(() -> {
			this.startQuest(1);
		}));
		this.UpdateMap.put("questwalka", new Thread(() -> {
			V_QuestInitializer.startQuest(V_QuestInitializer.getVillageQuest());
		}));
		this.UpdateMap.put("pressenter", new Thread(() -> {
			this.pressEnter();
		}));
		this.UpdateMap.put("savename", new Thread(() -> {
			boolean nameSet = false;
			while (!nameSet) {
				String name = this.getUserInput();
				if (name == null || name.trim().isEmpty()) {
					continue;
				}
				this.saveGameName = name;
				nameSet = true;
			}
		}));
		this.UpdateMap.put("getplayertext", new Thread(() -> {
			// boolean userInputsEven = userInput.length % 2 == 0;
			// // wait until player inputs something
			// while (userInput.length % 2 != (userInputsEven ? 1 : 0)) {
			// this.delay(3);
			// }
			// this.dialogEventStart(userInput[0]);
			I_prog.logger.log("waiting for actual input");
			String name = this.getUserInput();
			if (name == null || name.trim().isEmpty()) {
				name = "Bezimienny";
			}
			I_prog.logger.log("got input: " + name);
			this.dialogEventStart(name);
			if (V_QuestInitializer.getCurrentQuest() != null)
				V_QuestInitializer.getCurrentQuest().checkConditions();
		}));
		this.UpdateMap.put("checkconditions", new Thread(() -> {
			if (V_QuestInitializer.getCurrentQuest() != null)
				V_QuestInitializer.getCurrentQuest().checkConditions();
			I_prog.logger.log("checking conditions");
		}));
	}

	public String getAttribute(String attribute) {
		this.updateHashMaps();
		return (String) this.StringMap.get(attribute);
	}

	public void exec(String match) {
		Runnable r = (Runnable) this.UpdateMap.get(match);
		if (r == null)
			return;
		r.run();
	}

	private void characterCreator() {
		int x = workingAreaCenterY - 10;
		bajbaj: while (true) {
			this.clearWorkingArea();
			this.setTextCenter(x + 2, I_colors.Color.LightGreen.getString() + "Kreator postaci");
			this.setTextCenter(x + 4, I_colors.Color.Gold.getString() + "Wybierz rase postaci");
			this.setTextCenter(x + 6, I_colors.Color.LightGray.getString() + "1. Czlowiek  		+5 Intelligence");
			this.setTextCenter(x + 7, I_colors.Color.LightGray.getString() + "2. Krasnolud  +10 Vigor|-5 Agility");
			this.setTextCenter(x + 8, I_colors.Color.LightGray.getString() + "3. Elf  	+10 Agility|-5 Vigor");
			this.setTextCenter(x + 9, I_colors.Color.LightGray.getString() + "4. Ork  +10 Strength|-5 Intelligence");
			this.setTextCenter(x + 11,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Czlowiek"
							+ I_colors.Color.Gray.getString()
							+ "- czlowiek klasyczny taki no normanly ze  hej");
			this.setTextCenter(x + 12,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Krasnolud"
							+ I_colors.Color.Gray.getString()
							+ " - krasnoludek no taki maly cn jak maciek xdd");
			this.setTextCenter(x + 13,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Elf"
							+ I_colors.Color.Gray.getString()
							+ " - taki szczypior najak");
			this.setTextCenter(x + 14,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Ork"
							+ I_colors.Color.Gray.getString()
							+ " - disstream haha");
			inter.render(false);
			String input = this.getEnterlessUserInput();
			switch (input) {
				case "1":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales czlowieka!");
					this.rasa = "czlowiek";
					break bajbaj;
				case "2":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales krasnoluda!");
					this.rasa = "krasnolud";
					break bajbaj;
				case "3":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales elfa!");
					rasa = "elf";
					break bajbaj;
				case "4":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales orka!");
					rasa = "ork";
					break bajbaj;
				default:
					break;
			}
		}
		lajlaj: while (true) {
			this.clearWorkingArea();
			this.setTextCenter(x + 2, I_colors.Color.LightGreen.getString() + "Kreator postaci");
			this.setTextCenter(x + 4, I_colors.Color.Gold.getString() + "Wybierz klase postaci");
			this.setTextCenter(x + 6, I_colors.Color.LightGray.getString() + "1. Mag");
			this.setTextCenter(x + 7, I_colors.Color.LightGray.getString() + "2. Lucznik");
			this.setTextCenter(x + 8, I_colors.Color.LightGray.getString() + "3. Asasyn");
			this.setTextCenter(x + 9, I_colors.Color.LightGray.getString() + "4. Wojownik");
			this.setTextCenter(x + 11,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Mag"
							+ I_colors.Color.Gray.getString()
							+ "- postac ktora uzywa magii, ma srednie statystyki");
			this.setTextCenter(x + 12,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Lucznik"
							+ I_colors.Color.Gray.getString()
							+ " - postac ktora uzywa lukow, ma srednie statystyki");
			this.setTextCenter(x + 13,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Asasyn"
							+ I_colors.Color.Gray.getString()
							+ " - postac ktora uzywa nozy, ma jakies inne statystyki");
			this.setTextCenter(x + 14,
					inter.sumAnsiStyleCodes(I_colors.Color.LightGray.getString(), inter.underline) + "Wojownik"
							+ I_colors.Color.Gray.getString()
							+ " - ciezki byk uzywa cizkich broni jak uuu sigma");
			inter.render(false);
			String input = this.getEnterlessUserInput();
			switch (input) {
				case "1":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales maga!");
					this.afterSelectedClass(new II_g_mage(), x);
					break lajlaj;
				case "2":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales lucznika!");
					this.afterSelectedClass(new II_g_lucznik(), x);
					break lajlaj;
				case "3":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales asasyna!");
					this.afterSelectedClass(new II_g_asasyn(), x);
					break lajlaj;
				case "4":
					this.clearWorkingArea();
					this.setTextCenter(x + 9, I_colors.Color.DarkOrchid.getString() + "Brawo! Wybrales wojnika!");
					this.afterSelectedClass(new II_g_wojownik(), x);
					break lajlaj;
				default:
					break;
			}
		}

		this.clearWorkingArea();
		this.drawMessages();
		inter.render(false);
	}

	private void afterSelectedClass(II_gracz clas, int y) {
		clas.nameSet(this.player.nameGet());
		int numberOfPoints = 6;
		int[] randomized = new int[numberOfPoints];
		for (int i = 0; i < randomized.length; i++) {
			randomized[i] = this.random.generuj(0, 50);
		}
		int selected = 0;
		int pointsSubmitted = 0;

		boolean wybrStrength = false;
		boolean wybrVigor = false;
		boolean wybrAglility = false;
		boolean wybrSkill = false;
		boolean wybrIntelligence = false;// lub mozno spr cyz jsest rownr zero to nic nie dalo

		String pkt;
		// 6 - 1 odrzucamy
		// nie da sie do tej samej deugi roz doć
		loop: while (pointsSubmitted < numberOfPoints) {
			if (wybrStrength && wybrVigor && wybrIntelligence && wybrSkill && wybrAglility) {
				pkt = I_colors.Color.LightBlue.getString() + "Odrzucone punkty: ";
			} else {
				pkt = I_colors.Color.Cyan.getString() + "Dostepne punkty: ";
			}

			this.clearWorkingArea();
			renderPoints(y, randomized, selected, pkt);

			this.setTextCenter(y + 12,
					(wybrStrength ? I_colors.Color.Gray.getString() : "") + "Strength: " + clas.strengthGet());
			this.setTextCenter(y + 13,
					(wybrVigor ? I_colors.Color.Gray.getString() : "") + "Vigor: " + clas.vigorGet());
			this.setTextCenter(y + 14,
					(wybrAglility ? I_colors.Color.Gray.getString() : "") + "Agility: " + clas.agilityGet());
			this.setTextCenter(y + 15,
					(wybrSkill ? I_colors.Color.Gray.getString() : "") + "Skill: " + clas.skillGet());
			this.setTextCenter(y + 16, (wybrIntelligence ? I_colors.Color.Gray.getString() : "") + "Intelligence: "
					+ clas.intelligenceGet());

			inter.setText(53, y + 12, "1)");
			inter.setText(53, y + 13, "2)");
			inter.setText(53, y + 14, "3)");
			inter.setText(53, y + 15, "4)");
			inter.setText(53, y + 16, "5)");

			if (wybrStrength && wybrVigor && wybrIntelligence && wybrSkill && wybrAglility) {
				renderPoints(y, randomized, selected, pkt);
				this.inter.render(false);
				this.pressEnter();
				break loop;
			}

			this.setTextCenter(y + 18, I_colors.Color.LightBlue.getString()
					+ "Wybierz Punkty ktore chcesz rozdysponowac " + I_colors.Color.Gold.getString() + " (1-"
					+ randomized.length
					+ ")");
			inter.render(false);

			String input = this.getEnterlessUserInput();
			try {
				selected = Integer.parseInt(input);
			} catch (Exception e) {
				continue;
			}
			if (selected < 1)
				continue;
			if (selected > randomized.length)
				continue;
			selected--;
			renderPoints(y, randomized, selected, pkt);

			this.setTextCenter(y + 18,
					I_colors.Color.LightGreen.getString()
							+ "Wybierz statystyke ktorej chcesz zwiekszyc " + I_colors.Color.Gold.getString()
							+ "(1-5)");
			input = this.getEnterlessUserInput();

			switch (input) {
				case "1":
					if (wybrStrength) {
						this.setTextCenter(y + 22, I_colors.Color.Red.getString()
								+ "Nie mozna do tej samej statystyki dwa razy, bo eksplodujesz!");
						this.inter.render(false);
						this.pressEnter();
						continue loop;
					} else {
						clas.strengthSet(clas.strengthGet() + randomized[selected]);
						wybrStrength = true;
					}
					break;
				case "2":
					if (wybrVigor) {
						this.setTextCenter(y + 22, I_colors.Color.Red.getString()
								+ "Nie mozna do tej samej statystyki dwa razy, bo eksplodujesz!");
						this.inter.render(false);
						this.pressEnter();
						continue loop;
					} else {
						clas.vigorSet(clas.vigorGet() + randomized[selected]);
						wybrVigor = true;
					}
					break;
				case "3":
					if (wybrAglility) {
						this.setTextCenter(y + 22, I_colors.Color.Red.getString()
								+ "Nie mozna do tej samej statystyki dwa razy, bo eksplodujesz!");
						this.inter.render(false);
						this.pressEnter();
						continue loop;
					} else {
						clas.agilitySet(clas.agilityGet() + randomized[selected]);
						wybrAglility = true;
					}
					break;
				case "4":
					if (wybrSkill) {
						this.setTextCenter(y + 22, I_colors.Color.Red.getString()
								+ "Nie mozna do tej samej statystyki dwa razy, bo eksplodujesz!");
						this.inter.render(false);
						this.pressEnter();
						continue loop;
					} else {
						clas.skillSet(clas.skillGet() + randomized[selected]);
						wybrSkill = true;
					}
					break;
				case "5":
					if (wybrIntelligence) {
						this.setTextCenter(y + 22, I_colors.Color.Red.getString()
								+ "Nie mozna do tej samej statystyki dwa razy, bo eksplodujesz!");
						this.inter.render(false);
						this.pressEnter();
						continue loop;
					} else {
						clas.intelligenceSet(clas.intelligenceGet() + randomized[selected]);
						wybrIntelligence = true;
					}
					break;
				default:
					continue loop;
			}
			pointsSubmitted++;

			// remove from array
			for (int i = selected; i < randomized.length - 1; i++) {
				randomized[i] = randomized[i + 1];
			}
			int[] newRandomized = new int[randomized.length - 1];
			for (int i = 0; i < newRandomized.length; i++) {
				newRandomized[i] = randomized[i];
			}
			randomized = newRandomized;
		}
		clas.hpSet(clas.maxhpGet());
		this.player = clas; // jest to zakomentowane bo mapa odnosi sie do starego
		switch (rasa) {
			case "czlowiek":
				this.player.intelligenceSet(this.player.intelligenceGet() + 5);
				break;
			case "elf":
				this.player.agilitySet(this.player.agilityGet() + 10);
				this.player.vigorSet(this.player.vigorGet() - 5);
				break;
			case "ork":
				this.player.strengthSet(this.player.strengthGet() + 10);
				this.player.intelligenceSet(this.player.intelligenceGet() - 5);
				break;
			case "krasnolud":
				this.player.vigorSet(this.player.vigorGet() + 10);
				this.player.agilitySet(this.player.agilityGet() - 5);
				break;
		}
		this.mapa.setPlayer(this.player);
		// gracza, generatory muszą stworzyć metode do ustawiania obiektu gracza na
		// mapie (jak zmienia sie x i y nowego gracza to nie zmienia sie na mapie jego
		// położenie bo mapa odnosi sie do starego obiektu gracza)
	}

	private void renderPoints(int y, int[] randomized, int selected, String mess) {
		String points = mess;
		for (int i = 0; i < randomized.length; i++) {
			points += (selected == i ? inter.sumAnsiStyleCodes(inter.underline, I_colors.Color.Lavender.getString())
					: I_colors.Color.Lavender.getString()) + randomized[i] + I_colors.Color.White.getString()
					+ (i >= randomized.length - 1 ? "" : ", ");
		}
		this.setTextCenter(y + 10, points); // narysuj kielo punktuw
		inter.render(false);
	}

	private void handleUserInput() {
		///
		if (this.userInput[0] == null)
			return;
		this.userInputter.userInput(this.userInput[0]);
		if (V_QuestInitializer.getCurrentQuest() != null)
			V_QuestInitializer.getCurrentQuest().checkConditions();
	}

	private void userRound() {
		this.waitingForInput = true;
		while (!this.canEnter)
			this.delay(1);
		inter.getUserInput(inputX + new String(this.player.nameGet() + textForInput).length(), // TYP OBIEKTOWY
				inputY);
		this.pressedEnter = true;
		while (!canWait)
			this.delay(1);
		this.inter.showCursor();
		String userInput = inter.getUserInput(inputX + new String(this.player.nameGet() + textForInput).length(),
				inputY);
		this.inter.hideCursor();
		this.canWait = false;
		this.pressedEnter = false;
		this.waitingForInput = false;
		if (userInput != "" && userInput != null && userInput != " " && !userInput.startsWith(" "))
			this.addUserInput(userInput);
	}

	private void pressEnter() {
		this.clearForInput();
		inter.setText(inputX,
				inputY, this.enterString);
		inter.render(false);
		inter.getUserInput(inputX + new String(this.player.nameGet() + textForInput).length(),
				inputY);
		this.clearForInput();
	}

	private String getUserInput() {
		this.pressEnter();
		return getEnterlessUserInput();
	}

	private String getForcedUserInput() {
		this.pressEnterForced();
		return this.getEnterlessUserInputForced();
	}

	private void pressEnterForced() {
		this.clearForInput();
		inter.setText(inputX,
				inputY, this.enterString);
		inter.render(false);
		inter.getUserInputForced(inputX + new String(this.player.nameGet() + textForInput).length(),
				inputY);
		this.clearForInput();
	}

	private String getEnterlessUserInputForced() {

		this.clearForInput();
		this.renderForInput();
		inter.render(false);
		this.inter.showCursor();
		String input = inter.getUserInputForced(inputX + new String(this.player.nameGet() + textForInput).length(),
				inputY);
		this.inter.hideCursor();
		return input;

	}

	private String getEnterlessUserInput() {

		this.clearForInput();
		this.renderForInput();
		inter.render(false);
		this.inter.showCursor();
		String input = inter.getUserInput(inputX + new String(this.player.nameGet() + textForInput).length(),
				inputY);
		this.inter.hideCursor();
		return input;

	}

	private void addUserInput(String input) {
		this.userInput = this.addToStart(this.userInput, input);
		if (this.guiIndex == 0)
			this.addMessage(inter.Gold + this.player.nameGet(), inter.White + input);
		else
			this.addGuiMessage(inter.Gold + this.player.nameGet(), inter.White + input);
	}

	// normal messages
	public void addMessage(String author, String message) { // dodaje wiadomosci do arraya z wiadomosciami
		this.messages.add(0, new I_message(this, author, message, this.inputX, this.inputY - 4));
	}

	public void deleteMessage(int index) {
		this.messages.remove(index);
	}

	public void setMessage(int index, String author, String message) {
		I_message msg = this.messages.get(index);
		msg.setAuthor(author);
		msg.setMessage(message);
		this.messages.set(index, msg);
	}

	public I_message getMessage(int index) {
		return this.messages.get(index);
	}

	public ArrayList<I_message> getMessages() {
		return this.messages;
	}

	// gui messages
	public void addGuiMessage(String author, String message) {
		this.gui_messages.add(0, new I_message(this, author, message, this.inputX, this.inputY - 4));
	}

	public void deleteGuiMessage(int index) {
		this.gui_messages.remove(index);
	}

	public void setGuiMessage(int index, String author, String message) {
		I_message msg = this.gui_messages.get(index);
		msg.setAuthor(author);
		msg.setMessage(message);
		this.gui_messages.set(index, msg);
	}

	public I_message getGuiMessage(int index) {
		return this.gui_messages.get(index);
	}

	public ArrayList<I_message> getGuiMessages() {
		return this.gui_messages;
	}

	private String[] addToStart(String[] array, String input) {
		String[] newMessages = new String[array.length];
		newMessages[0] = input;
		for (int i = 1; i < newMessages.length; i++) {
			newMessages[i] = array[i - 1];
		}
		return newMessages;
	}

	public synchronized void addTypingAnimation(String author, String message) {
		if (!this.animateTyping) {
			this.addMessage(author, message);
			return;
		}
		this.addAnimation(new I_typingAnimation(this.typingSpeed, this, author, message));
	}

	public synchronized void addAnimation(I_animation animation) {
		this.animations.add(animation);
	}

	public synchronized void removeAnimation(I_animation animation) {
		this.animations.remove(animation);
	}

	public synchronized void pauseAnimation(I_animation animation) {
		try {
			this.animations.get(this.animations.indexOf(animation)).wait();
		} catch (Exception e) {
			I_prog.logger.error("Couldn't pause animation: " + e.getMessage());
			// System.out.println(e);
		}
	}

	public synchronized void resumeAnimation(I_animation animation) {
		this.animations.get(this.animations.indexOf(animation)).notify();
	}

	private void setTextCenter(int y, String text) {
		int x = (this.workingAreaWidth - inter.getColorlessString(text).length()) / 2;
		inter.setText(x, y, text);
	}

	private void clearWorkingArea() {
		for (int i = 1; i < this.workingAreaHeight; i++) {
			for (int j = 1; j < this.workingAreaWidth; j++) {
				inter.setText(j, i, " ");
			}
		}
	}

	private void trimMessages() {
		for (int i = this.maxMessages; i < messages.size(); i++) {
			messages.remove(i);
		}
	}

	private void clearMapArea() {
		int x = this.width - this.mapWidth - 2;
		int y = 0;
		int xMax = x + this.mapWidth - 1 + 2;
		int yMax = y + this.mapHeight - 1 + 2;

		for (int i = y; i < yMax; i++) {
			for (int j = x; j < xMax; j++) {
				inter.setText(j, i, " ");
			}
		}
	}

	public static void delay(int ms) {
		try {
			Thread.sleep(ms);
		} catch (Exception e) {
			I_prog.logger.error("Couldn't delay: " + e.getMessage());
			e.printStackTrace();
		}
	}

	public void render(boolean clear) {
		inter.render(clear);
	}

	public void setMaxFps(int fps) {
		this.maxAnimationFPS = fps;
	}

	public int getMaxFps() {
		return this.maxAnimationFPS;
	}

	public void setShowFPS(boolean show) {
		this.showFPS = show;
	}

	public boolean getShowFPS() {
		return this.showFPS;
	}

	// poruszanie graczem

	public boolean goUp() {
		return this.goUp(1);
	}

	public boolean goDown() {
		return this.goDown(1);
	}

	public boolean goLeft() {
		return this.goLeft(1);
	}

	public boolean goRight() {
		return this.goRight(1);
	}

	public boolean goUp(int number) {
		int oldY = this.player.yGet();
		this.player.ySet(this.player.yGet() + number);
		try {
			this.mapa.mapTick();
		} catch (Exception e) {
			I_prog.logger.error("Couldn't move up: " + e.getMessage());
			this.player.ySet(oldY);
			this.mapa.mapTick();
			return false;
		}
		return true;
	}

	public boolean goDown(int number) {
		int oldY = this.player.yGet();
		this.player.ySet(this.player.yGet() - number);
		try {
			this.mapa.mapTick();
		} catch (Exception e) {
			I_prog.logger.error("Couldn't move down: " + e.getMessage());
			this.player.ySet(oldY);
			this.mapa.mapTick();
			return false;
		}
		return true;
	}

	public boolean goLeft(int number) {
		int oldX = this.player.xGet();
		this.player.xSet(this.player.xGet() - number);
		try {
			this.mapa.mapTick();
		} catch (Exception e) {
			I_prog.logger.error("Couldn't move left: " + e.getMessage());
			this.player.xSet(oldX);
			this.mapa.mapTick();
			return false;
		}
		return true;
	}

	public boolean goRight(int number) {
		int oldX = this.player.xGet();
		this.player.xSet(this.player.xGet() + number);
		try {
			this.mapa.mapTick();
		} catch (Exception e) {
			I_prog.logger.error("Couldn't move right: " + e.getMessage());
			this.player.xSet(oldX);
			this.mapa.mapTick();
			return false;
		}
		return true;
	}

	public void rozejrzyj() {
		this.setGuiIndex(3);
	}

	public boolean isTileWalkable(int x, int y) {
		try {
			boolean isWalkable = true;
			int tmpX = this.player.xGet();
			int tmpY = this.player.yGet();
			this.player.xSet(x);
			this.player.ySet(y);
			try {
				this.mapa.mapTick();
			} catch (Exception e) {
				I_prog.logger.error("Couldn't check if tile is walkable: " + e.getMessage());
				isWalkable = false;
			}
			this.player.xSet(tmpX);
			this.player.ySet(tmpY);
			this.mapa.mapTick();
			return isWalkable;
		} catch (Exception e) {
			I_prog.logger.error("Couldn't check if tile is walkable: " + e.getMessage());
			return false;
		}
	}

	public void teleport(int x, int y) {
		this.player.xSet(x);
		this.player.ySet(y);
		this.mapa.mapTick();
	}

	public void setUsername(String username) {
		this.player.nameSet(username);
	}

	public String getUsername() {
		return this.player.nameGet();
	}

	private boolean checkAnimationsTyping(ArrayList<I_animation> animationList) {
		if (animationList.size() < 1)
			return false;
		if (animationList.get(0) instanceof I_typingAnimation)
			return true;
		return false;
	}

	public void updateMap() throws Exception {
		try {
			this.mapa.mapTick();
		} catch (Exception e) {
			I_prog.logger.error("Couldn't update map: " + e.getMessage());
			throw e;
		}
	}

	public void spawnNPC(II_entity entity, int x, int y) {
		I_prog.logger.log("Spawning npc at: " + x + ", " + y);
		this.mapa.spawnEntity(x, y, entity);
	}

	public String getNiceInt(int number) {
		if (number < 10)
			return "0" + number;
		return number + "";
	}

	public void setAsset3D(I_asset3D asset3d) {
		this.scene.resetObjects();
		this.asset3d = asset3d;
		I_Object3d grasso = new I_Object3d(asset3d, new I_Vertex3D(0, -10, 20),
				new I_Vertex3D((float) Math.toRadians(0), (float) Math.toRadians(0),
						(float) Math.toRadians(0)),
				new I_Vertex3D(1, 1, 1), true);
		this.scene.addObject(grasso);
	}

	public void startQuest(int questIndex) {
		try {
			V_QuestInitializer.startQuest(questIndex);
		} catch (Exception e) {
			I_prog.logger.error("Couldn't start quest: " + e.getMessage());
		}
	}

	// walka event
	public static void addWalkaEvent(I_e_walkaevent event) {
		walkaevents.add(event);
	}

	public static void removeWalkaEvent(I_e_walkaevent event) {
		walkaevents.remove(event);
	}

	private static void walkaEventWin() {
		for (int i = 0; i < walkaevents.size(); i++) {
			walkaevents.get(i).onPlayerWin();
		}
	}

	private static void walkaEventLose() {
		for (int i = 0; i < walkaevents.size(); i++) {
			walkaevents.get(i).onPlayerLose();
		}
	}

	// dialog event
	public static void addDialogEvent(I_e_dialogevent event) {
		I_prog.logger.log("Dialog event added: " + event.getClass().getName());
		dialogevents.add(event);
	}

	public static void removeDialogEvent(I_e_dialogevent event) {
		dialogevents.remove(event);
	}

	private static void dialogEventStart(String playerInput) {
		I_prog.logger.log("Dialog event start: " + playerInput + " " + dialogevents.size());
		for (int i = 0; i < dialogevents.size(); i++) {
			I_prog.logger.log("Dialog event start: " + playerInput + " " + dialogevents.get(i).getClass().getName());
			dialogevents.get(i).dialogEvent(playerInput);
		}
	}

	public void setGuiIndex(int i) {
		this.guiIndex = i;
		// trza AI dawac to wartosc skfdfjljdfjasdfakjdlfldjfdkjadf

	}

	public int getGuiIndex() {
		return this.guiIndex;
	}

	public void setX(int x) {
		this.player.xSet(x);
	}

	public int getX() {
		return this.player.xGet();
	}

	public int getY() {
		return this.player.yGet();
	}

	public void setY(int y) {
		this.player.ySet(y);
	}

	public II_gracz getPlayer() {
		return this.player;
	}

	public void enableDialogMode() {
		this.dialogMode = true;
	}

	public void disableDialogMode() {
		this.dialogMode = false;
	}

	public void setDialog(I_dialog dialog) {
		this.dialog = dialog;
		this.canEnter = false;
		this.canWait = false;
	}

	public boolean isWalka() {
		return this.guiIndex == 2;
	}

	public boolean isFirstRun() {
		return this.firstRun;
	}

	public String getSaveGameName() {
		return this.saveGameName;
	}

	public boolean setUsingSave(boolean usingSave) {
		return this.usingSave = usingSave;
	}

	public void closeGui() {
		this.guiIndex = 0;
		for (int i = 0; i < this.gui_oldMessages.size(); i++) {
			this.gui_oldMessages.get(i).setVisibility(false);
		}
		for (int i = 0; i < this.gui_messages.size(); i++) {
			this.gui_messages.get(i).setVisibility(false);
		}
	}
}
// pozdrawiam mame