//dziala
public class I_c_settime extends I_command {
    private I_userInput userInput;

    public I_c_settime(I_userInput userInput) {
        super("settime", "set time", "settime [int: hour]", I_colors.Color.Cyan);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            this.userInput.executeCommand("help", new String[] { "settime" });
            return;
        }
        int hour;
        try {
            hour = Integer.parseInt(args[0]);
        } catch (Exception e) {
            this.userInput.executeCommand("help", new String[] { "settime" });
            I_prog.logger.error("Couldn't parse hour: " + e.getMessage());
            return;
        }
        this.userInput.setTime(hour);
        I_prog.logger.log("Set time to " + hour);
    }
}
