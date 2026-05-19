public class I_c_playaudio extends I_command {
    private I_userInput userInput;

    public I_c_playaudio(I_userInput userInput) {
        super("playaudio", "Plays audio from assets", "playaudio [String: audio]", I_colors.Color.Cyan);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            this.userInput.executeCommand("closegui", new String[] { "closegui" });
            return;
        }

        String output = new String();
        for (String string : args) {
            output += string + " ";
        }

        switch (args[0]) {
            case "wolf":
                I_assets.audio.getWolf().play();
                break;
            case "deer":
                I_assets.audio.getDeer().play();
                break;
            case "typing":
                I_assets.audio.getTyping().play();
                break;
            case "teleport":
                I_assets.audio.getTeleport().play();
                break;
            default:
                break;
        }
        userInput.addSystemMessage("Playing audio: " + args[0]);
    }
}
