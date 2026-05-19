//dziala
public class I_c_startwalka extends I_command {
    private I_userInput userInput;

    public I_c_startwalka(I_userInput userInput) {
        super("startwalka", "Makes current npc say anything you want", "say [String: shit]", I_colors.Color.BlueViolet);
        this.userInput = userInput;
    }

    @Override
    public void execute(String[] args) {
        I_prog.main.startWalka();
    }
}
