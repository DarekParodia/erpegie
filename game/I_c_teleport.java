//dziala
public class I_c_teleport extends I_command {
    private I_userInput userInput;

    public I_c_teleport(I_userInput userInput) {
        super("tp", "Teleports player to specified coordinates", "tp [Int: X] [Int: Y]", I_colors.Color.Cyan);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            this.userInput.executeCommand("help", new String[] { "tp" });
            return;
        }
        int x;
        int y;
        try {
            x = Integer.parseInt(args[0]);
            y = Integer.parseInt(args[1]);
        } catch (Exception e) {
            this.userInput.executeCommand("help", new String[] { "tp" });
            I_prog.logger.error("Couldn't parse coordinates: " + e.getMessage());
            return;
        }
        this.userInput.addSystemMessage("Teleporting to " + x + " " + y);
        int lastX = this.userInput.getX();
        int lastY = this.userInput.getY();
        this.userInput.setX(x);
        this.userInput.setY(y);
        try {
            this.userInput.updateMap();
        } catch (Exception e) {
            I_prog.logger.error("Couldn't teleport: " + e.getMessage());
            this.userInput.addSystemMessage("Couldn't teleport");
            this.userInput.setX(lastX);
            this.userInput.setY(lastY);
        }
        I_prog.logger.log("Teleporting player to " + x + " " + y);
    }

    public String getDescription() {
        return I_colors.Color.Green.getString() + this.description;
    }
}
