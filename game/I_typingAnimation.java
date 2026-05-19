public class I_typingAnimation extends I_animation implements I_animationBase {
    private String author;
    private String message;
    private int frameCounter = 0;
    private boolean firstRun = false;
    private boolean exec = false;
    private String execName = "";
    private double deltaTime;
    private double startTime;
    private boolean hasEnded;

    public I_typingAnimation(int fps, I_main main, String author, String text) {
        super(fps, main);
        this.author = author;
        this.message = text;
        if (this.message.contains(this.main.ExecStart + "")) {
            this.exec = true;
            this.execName = this.message
                    .replaceAll(".*" + this.main.ExecStart + "(.*)" + this.main.ExecEnd + ".*", "$1")
                    .replaceAll(this.main.ExecStart + "", "").replaceAll(this.main.ExecEnd + "", "");
            I_prog.logger.log("exec name command: " + this.execName);
        }
    }

    public void run() {
        if (this.main.getGuiIndex() != 0) {
            if (this.exec) { // jesli jest exec to niech go wykonuje i konczy
                this.main.canEnter = false;

                if (execName.contains("/")) {
                    String[] args = execName.split(" ");
                    String execName = args[0].substring(1);
                    String[] execArgs = new String[args.length - 1];
                    for (int i = 1; i < args.length; i++) {
                        execArgs[i - 1] = args[i];
                    }
                    I_prog.logger.log("Executing command: " + execName + " with args: " + execArgs);
                    this.main.userInputter.executeCommand(execName, execArgs);
                } else
                    this.main.exec(this.execName);
                end();
                return;
            }

            if (!firstRun) { // jesli jest pierwsza klatka to wyczysc obszar do druku
                this.main.addGuiMessage(this.author, "");
                this.main.drawGuiMessages();
                this.main.clearForInput();
                firstRun = true;
            }

            this.deltaTime = (double) System.currentTimeMillis() - this.startTime; // oblicz roznice czasu miedzy
                                                                                   // ostatnia
                                                                                   // klatką
            if (this.deltaTime < 1000 / this.maxFPS) // jesli jeszcze nie pora na klatke to zakoncz metode
                return;

            this.startTime = System.currentTimeMillis();
            if (this.frameCounter < this.message.length()) { // jesli liczba wszystkich klatek jest mniejsza niz dlugosc
                                                             // tekstu to se rysuj tekst

                if (this.message.charAt(this.frameCounter) == this.main.AttributeStart) { // sprawdza jesli string
                                                                                          // zawiera
                                                                                          // jakies atrybuty np.
                                                                                          // %playername% i je podmienia
                    int startFrame = this.frameCounter;
                    String key = new String();
                    while (true) {
                        this.frameCounter++;
                        if (this.frameCounter > this.message.length())
                            break;
                        if (this.message.charAt(this.frameCounter) == this.main.AttributeEnd) {
                            break;
                        }
                        key += this.message.charAt(this.frameCounter);
                    }
                    String value = this.main.getAttribute(key);
                    this.message = this.message.replaceAll(this.main.AttributeStart + key + this.main.AttributeEnd,
                            value);
                    this.frameCounter = startFrame;
                }

                // if (this.message.charAt(this.frameCounter) == I_colors.charAck) { // sprawdza
                // jesli string zawiera
                // // jakies kolory i je podmienia
                // int startFrame = this.frameCounter;
                // String key = new String();
                // while (true) {
                // this.frameCounter++;
                // if (this.frameCounter > this.message.length())
                // break;
                // if (this.message.charAt(this.frameCounter) == I_colors.charNack) {
                // break;
                // }
                // key += this.message.charAt(this.frameCounter);
                // }
                // System.out.print(key);
                // this.message = this.message.replaceAll(I_colors.ack + key + I_colors.nack,
                // "");
                // this.frameCounter = startFrame;
                // }
            }

            this.main.canEnter = false;
            if (this.frameCounter < this.message.length()) {
                this.frameCounter += 1;
                if (this.frameCounter < this.message.length())
                    this.main.setGuiMessage(0, this.author, this.message.substring(0, this.frameCounter));
                else
                    this.main.setGuiMessage(0, this.author, this.message);
                this.main.drawSingleGuiMessage(0);
                this.main.clearForInput();
                // I_assets.audio.getTyping().play();
            } else {
                end();
            }
        } else {
            if (this.exec) { // jesli jest exec to niech go wykonuje i konczy
                this.main.canEnter = false;

                if (execName.contains("/")) {
                    String[] args = execName.split(" ");
                    String execName = args[0].substring(1);
                    String[] execArgs = new String[args.length - 1];
                    for (int i = 1; i < args.length; i++) {
                        execArgs[i - 1] = args[i];
                    }
                    I_prog.logger.log("Executing command: " + execName + " with args: " + execArgs);
                    this.main.userInputter.executeCommand(execName, execArgs);
                } else
                    this.main.exec(this.execName);
                end();
                return;
            }

            if (!firstRun) { // jesli jest pierwsza klatka to wyczysc obszar do druku
                this.main.addMessage(this.author, "");
                this.main.drawMessages();
                this.main.clearForInput();
                firstRun = true;
            }

            this.deltaTime = (double) System.currentTimeMillis() - this.startTime; // oblicz roznice czasu miedzy
                                                                                   // ostatnia
                                                                                   // klatką
            if (this.deltaTime < 1000 / this.maxFPS) // jesli jeszcze nie pora na klatke to zakoncz metode
                return;

            this.startTime = System.currentTimeMillis();
            if (this.frameCounter < this.message.length()) { // jesli liczba wszystkich klatek jest mniejsza niz dlugosc
                                                             // tekstu to se rysuj tekst

                if (this.message.charAt(this.frameCounter) == this.main.AttributeStart) { // sprawdza jesli string
                                                                                          // zawiera
                                                                                          // jakies atrybuty np.
                                                                                          // %playername% i je podmienia
                    int startFrame = this.frameCounter;
                    String key = new String();
                    while (true) {
                        this.frameCounter++;
                        if (this.frameCounter > this.message.length())
                            break;
                        if (this.message.charAt(this.frameCounter) == this.main.AttributeEnd) {
                            break;
                        }
                        key += this.message.charAt(this.frameCounter);
                    }
                    String value = this.main.getAttribute(key);
                    this.message = this.message.replaceAll(this.main.AttributeStart + key + this.main.AttributeEnd,
                            value);
                    this.frameCounter = startFrame;
                }

                // if (this.message.charAt(this.frameCounter) == I_colors.charAck) { // sprawdza
                // jesli string zawiera
                // // jakies kolory i je podmienia
                // int startFrame = this.frameCounter;
                // String key = new String();
                // while (true) {
                // this.frameCounter++;
                // if (this.frameCounter > this.message.length())
                // break;
                // if (this.message.charAt(this.frameCounter) == I_colors.charNack) {
                // break;
                // }
                // key += this.message.charAt(this.frameCounter);
                // }
                // System.out.print(key);
                // this.message = this.message.replaceAll(I_colors.ack + key + I_colors.nack,
                // "");
                // this.frameCounter = startFrame;
                // }
            }

            this.main.canEnter = false;
            if (this.frameCounter < this.message.length()) {
                this.frameCounter += 1;
                if (this.frameCounter < this.message.length())
                    this.main.setMessage(0, this.author, this.message.substring(0, this.frameCounter));
                else
                    this.main.setMessage(0, this.author, this.message);
                this.main.drawSingleMessage(0);
                this.main.clearForInput();
                // I_assets.audio.getTyping().play();
            } else {
                end();
            }
        }
    }

    public void end() {
        this.hasEnded = true;
    }

    public boolean hasEnded() {
        return this.hasEnded;
    }

}
