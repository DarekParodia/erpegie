public class I_c_showeq extends I_command {
    private I_userInput userInput;

    public I_c_showeq(I_userInput userInput) {
        super("showeq", "Opens inventory", "showeq", I_colors.Color.BlueViolet);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        I_prog.main.setGuiIndex(1);
        I_prog.logger.log("showing eq");
        userInput.addSystemMessage("showing eq");

    }
}
