//dziala
public class I_c_startquest extends I_command {
    private I_userInput userInput;

    public I_c_startquest(I_userInput userInput) {
        super("startquest", "Makes current npc say anything you want", "say [String: shit]", I_colors.Color.BlueViolet);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            this.userInput.executeCommand("help", new String[] { "startquest" });
            return;
        }
        String output = new String();
        for (String string : args) {
            output += string + " ";
        }
        I_prog.main.startQuest(Integer.parseInt(output.trim()));
    }
}
