import java.util.HashMap;

public class I_userInput {
    // private boolean hasEnteredName = false;
    // private boolean isCreatingCharacter = true;
    private I_main main;
    private char commandPrefix = '/';
    private String systemName = "System";
    private String rozmowca;
    private HashMap<String, I_command> commandList = new HashMap<>();// basically asscocajcyjea
    private VI_checkInput checkInput;

    public I_userInput(I_main main) {
        this.commandPrefix = '/';
        this.systemName = "System";
        this.commandList = new HashMap<String, I_command>();
        this.main = main;
        this.rozmowca = this.main.inter.Green + "Kasztelan" + this.main.inter.LightGray;
        this.checkInput = new VI_checkInput(this);
        this.commandList.put("say", new I_c_say(this));
        this.commandList.put("help", new I_c_help(this));
        this.commandList.put("tp", new I_c_teleport(this));
        this.commandList.put("settime", new I_c_settime(this));
        this.commandList.put("view3d", new I_c_view3D(this));
        this.commandList.put("showeq", new I_c_showeq(this));
        this.commandList.put("showwalka", new I_c_walka(this));
        this.commandList.put("closegui", new I_c_closegui(this));
        this.commandList.put("playaudio", new I_c_playaudio(this));
        this.commandList.put("startwalka", new I_c_startwalka(this));
        this.commandList.put("setgui", new I_c_setgui(this));
        this.commandList.put("startquest", new I_c_startquest(this));
    }

    void userInput(String text) {
        if (text.startsWith(this.commandPrefix + "")) {
            this.commandHandler(text);
            return;
        }
        I_prog.logger.info("User said: " + text);

        if (text.contains("pokazmitodrzewo")) {
            this.executeCommand("view3d", new String[] { "tree" });
            return;
        }

        if (text.contains("schowajmitodrzewo")) {
            this.executeCommand("view3d");
            return;
        }

        this.addRozmowcaMessage(this.checkInput.sprawdz(text));
        // this.addRozmowcaMessage(text);
    }

    void commandHandler(String text) {
        if (!text.startsWith(this.commandPrefix + "")) {
            I_prog.logger.error("User tried to execute a command without a prefix: " + text);
            return;
        }
        I_prog.logger.info("User entered a command: " + text);
        String[] commandWords = text.substring(1).split(" ");
        String command = commandWords[0]; // command to polecenie do wykonania
        String[] args = new String[commandWords.length - 1]; // args to są argumenty wprowadzone do komendy
        for (int i = 1; i < commandWords.length; i++) {
            args[i - 1] = commandWords[i];
        }

        if (this.commandList.containsKey(command)) {
            this.commandList.get(command).execute(args);
        } else {
            this.addSystemMessage(I_colors.Color.Red.getString() + "command not found. please use "
                    + I_colors.Color.Gold.getString() + "/help");
        }
    }

    public void addRozmowcaMessage(String text) {
        I_prog.logger.info(this.main.inter.getColorlessString(this.rozmowca) + " said: "
                + this.main.inter.getColorlessString(text));
        this.main.addTypingAnimation(this.rozmowca, text);
    }

    public void executeCommand(String commandKey, String args[]) {
        I_prog.logger.log("Executing command: " + commandKey + " with args: " + args);
        this.commandList.get(commandKey).execute(args);
    }

    public void executeCommand(String commandKey) {
        I_prog.logger.log("Executing command: " + commandKey);
        this.commandList.get(commandKey).execute(null);
    }

    public void addMessage(String author, String text) {
        this.main.addTypingAnimation(author, text);
        I_prog.logger.info(
                this.main.inter.getColorlessString(author) + " said: " + this.main.inter.getColorlessString(text));
    }

    public void addSystemMessage(String text) {
        this.addMessage(this.systemName, text);
        I_prog.logger.info("System Message: " + this.main.inter.getColorlessString(text));
    }

    public void addUserMessage(String text) {
        this.addMessage(I_colors.Color.Gold.getString() + this.main.getUsername() + I_colors.Color.Gold.getString(),
                text);
    }

    public HashMap<String, I_command> getCommandList() {
        return this.commandList;
    }

    public String getRozmowca() {
        return this.rozmowca;
    }

    public II_entity getEnemy() {
        return this.checkInput.getEnemy();
    }

    public void goUp() {
        this.main.goUp();
    }

    public void goDown() {
        this.main.goDown();
    }

    public void goRight() {
        this.main.goRight();
    }

    public void goLeft() {
        this.main.goLeft();
    }

    public void showEq() {
        // this.main.drawEkwipunek();
    }

    public boolean isTileWalkable(int x, int y) {
        return this.main.isTileWalkable(x, y);
    }

    public int getX() {
        return this.main.player.xGet();
    }

    public int getY() {
        return this.main.player.yGet();
    }

    public II_gracz getPlayer() {
        return this.main.player;
    }

    public void setX(int x) {
        this.main.player.xSet(x);
    }

    public void setY(int y) {
        this.main.player.ySet(y);
    }

    public void setRozmowca(String rozmownca) {
        this.rozmowca = rozmownca;
    }

    public void setPlayer(II_gracz player) {
        this.main.player = player;
    }

    public void setTime(int hour) {
        this.main.mapa.getDaylight().setHour(hour);
    }

    void updateMap() throws Exception {
        try {
            this.main.updateMap();
        } catch (Exception e) {
            I_prog.logger.error("Couldn't update map: " + e.getMessage());
            throw e;
        }
    }

}
