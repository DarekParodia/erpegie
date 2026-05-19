public class I_c_walka extends I_command {
    private I_userInput userInput;

    public I_c_walka(I_userInput userInput) {
        super("showwalka", "Opens walka gui", "showwalka", I_colors.Color.BlueViolet);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        I_prog.main.setGuiIndex(2);
        I_prog.logger.log("showing walka");
        userInput.addSystemMessage("shoewing walka");
    }
}
