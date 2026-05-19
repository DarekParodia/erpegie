//dziala
public class I_c_say extends I_command {
    private I_userInput userInput;

    public I_c_say(I_userInput userInput) {
        super("say", "Makes current npc say anything you want", "say [String: shit]", I_colors.Color.BlueViolet);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            this.userInput.executeCommand("help", new String[] { "say" });
            return;
        }
        String output = new String();
        for (String string : args) {
            output += string + " ";
        }
        this.userInput.addRozmowcaMessage(output);
    }
}
