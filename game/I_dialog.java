import java.io.File;
import java.util.Scanner;

public class I_dialog {
    private final File dialog;
    private Scanner scanner;
    private final String attributePrefix = "%";
    private final String attributeSuffix = "%";
    private final String inputPrefix = "!";
    private final String inputSuffix = "!";
    private final String attributeRegex = "\\" + this.attributePrefix + "([a-z]*[A-z]*[0-9]*?)" + "\\"
            + this.attributeSuffix;
    private final String inputRegex = this.inputPrefix + "(.*)" + this.inputSuffix;
    private final I_main main;

    public I_dialog(I_main main, String filename) {
        this.main = main;
        this.dialog = new File(filename);
        try {
            this.scanner = new Scanner(this.dialog);
        } catch (Exception e) {
            I_prog.logger.error(e.getMessage());
        }
    }

    public String getLine() {
        String line;
        try {
            line = this.scanner.nextLine();
        } catch (Exception e) {
            I_prog.logger.error(e.getMessage());
            return "";
        }
        // go through all attributes
        // while (line.matches(".*" + this.attributeRegex + ".*")) {
        // String match = line.replaceAll(".*" + this.attributeRegex + ".*",
        // "$1").replaceAll("%", "");
        // String value = this.main.getAttribute(match);
        // line = line.replaceFirst(attributeRegex, value);
        // }

        while (line.matches(".*" + this.attributeRegex + ".*")) {
            String match = line.replaceAll(".*" + this.attributeRegex + ".*", "$1").replaceAll("%", "");
            line = line.replaceFirst(attributeRegex, this.main.AttributeStart + match + this.main.AttributeEnd);
        }

        // go through all inputs
        while (line.matches(".*" + this.inputRegex + ".*")) {
            String match = line.replaceAll(".*" + this.inputRegex + ".*", "$1").replaceAll("\\*", "");
            line = line.replaceFirst(inputRegex, this.main.ExecStart + match + this.main.ExecEnd); // informuje
                                                                                                   // typinganimation ze
                                                                                                   // bedzie wykonywana
                                                                                                   // metoda z maina i
                                                                                                   // ze ma nic nie
                                                                                                   // pisac
            return this.main.ExecStart + match + this.main.ExecEnd;
        }

        return line;
    }

    public boolean hasNextLine() {
        return this.scanner.hasNextLine();
    }

}