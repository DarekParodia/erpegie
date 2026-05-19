import java.util.Scanner;

public class I_menu {

        I_interfejs inter;
        I_main main;
        String wybor = "";
        String wybor2 = "";
        String text;
        String ustawieniatext;

        public I_menu(I_interfejs interfe, I_main main) { // konstruktor interfejs
                this.inter = interfe;
                this.main = main;
                this.text = inter.rainbow(this.logo3, 0);
                this.ustawieniatext = inter.rainbow(this.UstawieniaString, 0);
        }

        public int mainMenu() {
                String userChoice = ""; // wybor gracza po wpisaniu
                while (!userChoice.equals("1") && !userChoice.equals("2") && !userChoice.equals("3")
                                && !userChoice.equals("4") && !userChoice.equals("5")) {
                        inter.drawFrame();
                        inter.setText(54, 1, 1000, 1000, this.text, true);

                        int x = 89, y = 18;

                        if (I_prog.getSaves().length > 0) {
                                inter.setText(x - 10, y - 2, 1000, 1000, I_colors.Color.Cyan.getString() + continue1,
                                                true);
                                y += 5;
                        }

                        inter.setText(x, y, 1000, 1000, inter.getColor(0, 250, 5) + start1, true);
                        inter.setText(x - 9, y + 5, 1000, 1000, I_colors.Color.BlueViolet.getString() + wczytaj1,
                                        true);
                        inter.setText(x - 13, y + 11, 1000, 1000, I_colors.Color.Yellow.getString() + ustawienia1,
                                        true);
                        inter.setText(x - 5, y + 17, 1000, 1000, I_colors.Color.Red.getString() + wyjdz1, true);
                        inter.animRender(true, 4000);
                        userChoice = inter.getUserInput(2, 48); // wybór gracza od scannera

                        if (userChoice.equals("1")) {
                                return 1;
                        }
                        if (userChoice.equals("2")) {
                                if (!this.wczytajMenu()) {
                                        mainMenu();
                                }
                        }

                        if (userChoice.equals("3")) {
                                this.ustawienia();
                                return 6;
                        }
                        if (userChoice.equals("4")) {
                                I_prog.wyjdzzgry();
                                return 4;
                        }

                        if (userChoice.equals("0") && I_prog.getSaves().length > 0) {
                                if (I_prog.loadLastestGame())
                                        return 1;
                                else
                                        I_prog.logger.error("Nie znaleziono zapisu");
                        }
                }

                return 1;
        }

        private void ustawienia() {
                String userChoice = "";
                Scanner scanner = new Scanner(System.in);
                while (!userChoice.equals("2") && !userChoice.equals("4") && !userChoice.equals("5")) {
                        inter.drawFrame();
                        inter.setText(5, 2, 1000, 1000, this.ustawieniatext, true);
                        inter.drawFrame(6, 13, 36, 23);
                        inter.setText(5, 10,
                                        "Wybierz numer ustawienia" + I_colors.Color.Red.getString() + " (1 lub 2) "
                                                        + I_colors.Color.White.getString() + "i wartosc ustawienia"
                                                        + I_colors.Color.Red.getString()
                                                        + " (np. 1 10 - ustawia maksymalna wartosc FPS na 10):");

                        inter.setText(10, 15, I_colors.Color.White.getString() + "1. Max Fps - " + wybor2);
                        inter.setText(10, 16, "   Aktualne FPS - " + main.getMaxFps());
                        inter.setText(10, 17, ""); // + wybor3);
                        inter.setText(10, 21, I_colors.Color.White.getString() + "2. Wyjscie z menu ");
                        inter.animRender(true, 4000);
                        userChoice = inter.getUserInput(12, 39);

                        String[] choices = userChoice.split(" ");
                        if (choices.length == 2) {
                                int option = choices[0].matches("\\d+") ? Integer.parseInt(choices[0]) : -1;
                                int value = choices[1].matches("\\d+") ? Integer.parseInt(choices[1]) : -1;
                                switch (option) {
                                        case 1:
                                                // this.wybor = String.valueOf(value);
                                                // break;
                                                this.wybor2 = String.valueOf(value);
                                                main.setMaxFps(value);
                                                break;

                                }

                                if (value > 200) {
                                        inter.setText(6, 25, I_colors.Color.Orange.getString()
                                                        + "nie ustawiaj wiecej niz 200 FPS bo twoj komputer i tak tego nie uciagnie gagatku...");
                                        main.setMaxFps(200);
                                        this.wybor2 = "200";
                                }

                        }

                        if (userChoice.equals("2")) {
                                this.mainMenu();
                        }

                }
        }

        protected boolean wczytajMenu() {
                boolean correctChoice = false;
                while (!correctChoice) {
                        inter.drawFrame();

                        inter.setText(8, 1, 1000, 1000, inter.rainbow(this.wczytaj2, 0), true);

                        int x = 10, y = 11;
                        inter.setText(10, y, "Wybierz save:             (gra zapisuje sie automatycznie przy wyjsciu)");
                        String[] saves = I_prog.getSaves();

                        // draw frame
                        inter.drawFrame(x - 3, y - 2, 82, y + saves.length + 4);

                        inter.setText(x, y + 2 + saves.length + 2, 1000, 1000,
                                        "# " + I_colors.Color.LightRed.getString() + "0. Powrot do menu glownego "
                                                        + inter.ResetColors + " #",
                                        true);

                        if (saves.length <= 0) {
                                inter.setText(x, y + 2, "Brak zapisow");
                                inter.animRender(true, 4000);
                                inter.getUserInput(0, 0);
                                return false;
                        }

                        for (int i = 0; i < saves.length; i++) {
                                inter.setText(x, y + 2 + i, (i + 1) + ". " + saves[i]);
                        }

                        inter.animRender(true, 4000);

                        String userChoice = inter.getUserInput(12, 39);
                        int choice = -1;

                        try {
                                choice = Integer.parseInt(userChoice);
                        } catch (NumberFormatException e) {
                                inter.setText(x, y + 7, "Niepoprawny wybor");
                                continue;
                        }

                        if (choice == 0) {
                                return false;
                        }

                        if (choice > 0 && choice <= saves.length) {
                                if (I_prog.loadGame(saves[choice - 1])) {
                                        correctChoice = true;
                                        break;
                                } else {
                                        inter.setText(x, y + 7, "Nie znaleziono zapisu");
                                }
                        } else {
                                inter.setText(x, y + 7, "Niepoprawny wybor");
                        }
                }
                return true;
        }

        private String logo = " _____                                                                     _____ \r\n"
                        + //
                        "( ___ )-------------------------------------------------------------------( ___ )\r\n"
                        + //
                        " |   |                                                                     |   | \r\n"
                        + //
                        " |   |                                                                     |   | \r\n"
                        + //
                        " |   |                                                                     |   | \r\n"
                        + //
                        " |   |         ______               ______                      _          |   | \r\n"
                        + //
                        " |   |        / ____/________ _    / ____/________  ___  ____ _(_)__       |   | \r\n"
                        + //
                        " |   |       / / __/ ___/ __ `/   / __/ / ___/ __ \\/ _ \\/ __ `/ / _ \\      |   | \r\n"
                        + //
                        " |   |      / /_/ / /  / /_/ /   / /___/ /  / /_/ /  __/ /_/ / /  __/      |   | \r\n"
                        + //
                        " |   |      \\____/_/   \\__,_/   /_____/_/  / .___/\\___/\\__, /_/\\___/       |   | \r\n"
                        + //
                        " |   |                                    /_/         /____/               |   | \r\n"
                        + //
                        " |   |                                                                     |   | \r\n"
                        + //
                        " |   |                                                                     |   | \r\n"
                        + //
                        " |___|                                                                     |___| \r\n"
                        + //
                        "(_____)-------------------------------------------------------------------(_____) ";

        private String UstawieniaString = " _   _ _____ _____ ___  _    _ _____ _____ _   _ _____  ___  \r\n" + //
                        "| | | /  ___|_   _/ _ \\| |  | |_   _|  ___| \\ | |_   _|/ _ \\ \r\n" + //
                        "| | | \\ `--.  | |/ /_\\ \\ |  | | | | | |__ |  \\| | | | / /_\\ \\\r\n" + //
                        "| | | |`--. \\ | ||  _  | |/\\| | | | |  __|| . ` | | | |  _  |\r\n" + //
                        "| |_| /\\__/ / | || | | \\  /\\  /_| |_| |___| |\\  |_| |_| | | |\r\n" + //
                        " \\___/\\____/  \\_/\\_| |_/\\/  \\/ \\___/\\____/\\_| \\_/\\___/\\_| |_/\r\n" + //
                        "                                                             \r\n";
        private String logo2 = "\n" + //
                        " ____                      ____                                                \n" + //
                        "/\\  _`\\                   /\\  _`\\                                 __           \n" + //
                        "\\ \\ \\L\\_\\  _ __    __     \\ \\ \\L\\_\\  _ __   _____      __     __ /\\_\\     __   \n"
                        + //
                        " \\ \\ \\L_L /\\`'__\\/'__`\\    \\ \\  _\\L /\\`'__\\/\\ '__`\\  /'__`\\ /'_ `\\/\\ \\  /'__`\\ \n"
                        + //
                        "  \\ \\ \\/, \\ \\ \\//\\ \\L\\.\\_   \\ \\ \\L\\ \\ \\ \\/ \\ \\ \\L\\ \\/\\  __//\\ \\L\\ \\ \\ \\/\\  __/ \n"
                        + //
                        "   \\ \\____/\\ \\_\\\\ \\__/.\\_\\   \\ \\____/\\ \\_\\  \\ \\ ,__/\\ \\____\\ \\____ \\ \\_\\ \\____\\\n"
                        + //
                        "    \\/___/  \\/_/ \\/__/\\/_/    \\/___/  \\/_/   \\ \\ \\/  \\/____/\\/___L\\ \\/_/\\/____/\n"
                        + //
                        "                                              \\ \\_\\           /\\____/          \n" + //
                        "                                               \\/_/           \\_/__/           \n" + //
                        "";

        private String logo3 = "\n" + //
                        "                                                                                                    \n"
                        + //
                        " @@@@@@@@  @@@@@@@    @@@@@@      @@@@@@@@  @@@@@@@   @@@@@@@   @@@@@@@@   @@@@@@@@  @@@  @@@@@@@@  \n"
                        + //
                        "@@@@@@@@@  @@@@@@@@  @@@@@@@@     @@@@@@@@  @@@@@@@@  @@@@@@@@  @@@@@@@@  @@@@@@@@@  @@@  @@@@@@@@  \n"
                        + //
                        "!@@        @@!  @@@  @@!  @@@     @@!       @@!  @@@  @@!  @@@  @@!       !@@        @@!  @@!       \n"
                        + //
                        "!@!        !@!  @!@  !@!  @!@     !@!       !@!  @!@  !@!  @!@  !@!       !@!        !@!  !@!       \n"
                        + //
                        "!@! @!@!@  @!@!!@!   @!@!@!@!     @!!!:!    @!@!!@!   @!@@!@!   @!!!:!    !@! @!@!@  !!@  @!!!:!    \n"
                        + //
                        "!!! !!@!!  !!@!@!    !!!@!!!!     !!!!!:    !!@!@!    !!@!!!    !!!!!:    !!! !!@!!  !!!  !!!!!:    \n"
                        + //
                        ":!!   !!:  !!: :!!   !!:  !!!     !!:       !!: :!!   !!:       !!:       :!!   !!:  !!:  !!:       \n"
                        + //
                        ":!:   !::  :!:  !:!  :!:  !:!     :!:       :!:  !:!  :!:       :!:       :!:   !::  :!:  :!:       \n"
                        + //
                        " ::: ::::  ::   :::  ::   :::      :: ::::  ::   :::   ::        :: ::::   ::: ::::   ::   :: ::::  \n"
                        + //
                        " :: :: :    :   : :   :   : :     : :: ::    :   : :   :        : :: ::    :: :: :   :    : :: ::   \n"
                        + //
                        "                                                                                                    \n"
                        + //
                        "";

        private String start1 = " _     ____  _             _   \n" + //
                        "/ |   / ___|| |_ __ _ _ __| |_ \n" + //
                        "| |   \\___ \\| __/ _` | '__| __|\n" + //
                        "| |_   ___) | || (_| | |  | |_ \n" + //
                        "|_(_) |____/ \\__\\__,_|_|   \\__|";

        private String wczytaj1 = " ____     __        __             _         _ \n" + //
                        "|___ \\    \\ \\      / ___ _____   _| |_ __ _ (_)\n" + //
                        "  __) |    \\ \\ /\\ / / __|_  | | | | __/ _` || |\n" + //
                        " / __/ _    \\ V  V | (__ / /| |_| | || (_| || |\n" + //
                        "|_____(_)    \\_/\\_/ \\___/___|\\__, |\\__\\__,__/ |\n" + //
                        "                             |___/        |__/ ";

        private String ustawienia1 = " _____    _   _     _                 _            _       \n" + //
                        "|___ /   | | | |___| |_ __ ___      _(_) ___ _ __ (_) __ _ \n" + //
                        "  |_ \\   | | | / __| __/ _` \\ \\ /\\ / | |/ _ | '_ \\| |/ _` |\n" + //
                        " ___) _  | |_| \\__ | || (_| |\\ V  V /| |  __| | | | | (_| |\n" + //
                        "|____(_)  \\___/|___/\\__\\__,_| \\_/\\_/ |_|\\___|_| |_|_|\\__,_|";

        private String wyjdz1 = " _  _     __        __      _     _   _ \n" + //
                        "| || |    \\ \\      / _   _ (_) __| |_/_/\n" + //
                        "| || |_    \\ \\ /\\ / | | | || |/ _` |_  /\n" + //
                        "|__   __    \\ V  V /| |_| || | (_| |/ / \n" + //
                        "   |_|(_)    \\_/\\_/  \\__, _/ |\\__,_/___|\n" + //
                        "                     |___|__/           ";

        private String wczytaj2 = "\r\n" + //
                        " _    _ _____  ________   _______ ___     ___ \r\n" + //
                        "| |  | /  __ \\|___  /\\ \\ / /_   _/ _ \\   |_  |\r\n" + //
                        "| |  | | /  \\/   / /  \\ V /  | |/ /_\\ \\    | |\r\n" + //
                        "| |/\\| | |      / /    \\ /   | ||  _  |    | |\r\n" + //
                        "\\  /\\  / \\__/\\./ /___  | |   | || | | |/\\__/ /\r\n" + //
                        " \\/  \\/ \\____/\\_____/  \\_/   \\_/\\_| |_/\\____/ \r\n" + //
                        "                                              \r\n" + //
                        "                                              \r\n" + //
                        "";

        private String continue1 = "\n" + //
                        "   ___      ____            _   _                  \n" + //
                        "  / _ \\    / ___|___  _ __ | |_(_)_ __  _   _  ___ \n" + //
                        " | | | |  | |   / _ \\| '_ \\| __| | '_ \\| | | |/ _ \\\n" + //
                        " | |_| |  | |__| (_) | | | | |_| | | | | |_| |  __/\n" + //
                        "  \\___(_)  \\____\\___/|_| |_|\\__|_|_| |_|\\__,_|\\___|\n" + //
                        "                                                   \n" + //
                        "";
}
