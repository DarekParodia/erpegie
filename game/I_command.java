public abstract class I_command {
    private String command;
    protected String description;
    private String usage;
    private I_colors.Color color = I_colors.Color.White;

    public I_command(String command, String description, String usage) {
        this.usage = usage;
        this.command = command;
        this.description = description;
    }

    public I_command(String command, String description, String usage, I_colors.Color Color) {
        this.usage = usage;
        this.command = command;
        this.description = description;
        this.color = Color;
    }

    public String getCommand() {
        return this.command;
    }

    public String getDescription() {
        return this.description;
    }

    public String getUsage() {
        return this.usage;
    }

    public I_colors.Color getColor() {
        return this.color;
    }

    public abstract void execute(final String[] args);
}
