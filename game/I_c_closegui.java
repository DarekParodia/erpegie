public class I_c_closegui extends I_command {
    private I_userInput userInput;

    public I_c_closegui(I_userInput userInput) {
        super("closegui", "Closes current opened gui", "closegui", I_colors.Color.BlueViolet);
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

        I_prog.main.closeGui();
        I_prog.logger.log("resetting gui");
        userInput.addSystemMessage("resetting gui");
    }
}
