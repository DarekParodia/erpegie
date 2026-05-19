import java.util.HashMap;

public class I_c_help extends I_command {
    private I_userInput userInput;

    public I_c_help(I_userInput userInput) {
        super("help", "Displays help", "help [String command]", I_colors.Color.Gold);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            this.help();
            return;
        }
    }

    private void help() {
        HashMap<String, I_command> commandList = this.userInput.getCommandList();
        String[] keys = commandList.keySet().toArray(new String[commandList.size()]);
        String output = "";
        for (int i = 0; i < keys.length; i++) {
            output += commandList.get(keys[i]).getColor().getString() + keys[i] + (i == keys.length - 1 ? "" : ", ");
        }
        this.userInput.addSystemMessage("Available commands: " + output);
    }
}
