public class I_colors {
    public static final String ack = (char) 0x06 + "";
    public static final String nack = (char) 0x15 + "";
    public static final char charAck = (char) 0x06;
    public static final char charNack = (char) 0x15;

    public enum Color {
        Black(0x000000),
        White(0xffffff),
        Red(0xff0000),
        Green(0x00ff00),
        Blue(0x0000ff),
        Yellow(0xffff00),
        Cyan(0x00ffff),
        Magenta(0xff00ff),
        Purple(0x4b0082),
        Orange(0xffa500),
        Brown(0x8b4513),
        Gray(0x808080),
        DarkGray(0x404040),
        LightGray(0xd9d9d9),
        LightGreen(0x66ff66),
        LightBlue(0x6666ff),
        Gold(0xffd700),
        Pink(0xffc0cb),
        Lavender(0xE6E6FA),
        Orchid(0xDA70D6),
        Violet(0xEE82EE),
        Fuchsia(0xFF00FF),
        MediumOrchid(0xBA55D3),
        MediumPurple(0x9370DB),
        BlueViolet(0x8A2BE2),
        DarkViolet(0x9400D3),
        DarkOrchid(0x9932CC),
        DarkMagenta(0x8B008B),
        Indigo(0x4B0082),
        SlateBlue(0x6A5ACD),
        DarkSlateBlue(0x483D8B),
        MediumSlateBlue(0x7B68EE),
        RoadGray(0x484954),
        WellGray(0x50635e),
        ChestBrow(0x91452),
        DarkRed(0x730000),
        LightRed(0xf55656),
        LightGrayPlus(0x736262);

        private int hex;
        private I_colors I_colors = new I_colors();
        private final String ack = (char) 0x06 + "";
        private final String nack = (char) 0x15 + "";

        Color(int hex) {
            this.hex = hex;
        }

        public int getHex() {
            return this.hex;
        }

        public String getString() {
            int r = (this.hex >> 16) & 0xff;
            int g = (this.hex >> 8) & 0xff;
            int b = this.hex & 0xff;
            return this.getColor(r, g, b);
        }

        private String getColor(int r, int g, int b) {
            if (r > 255)
                r = 255;
            if (g > 255)
                g = 255;
            if (b > 255)
                b = 255;

            if (r < 0)
                r = 0;
            if (g < 0)
                g = 0;
            if (b < 0)
                b = 0;
            return this.ack + "\033[38;2;" + r + ";" + g + ";" + b + "m" + this.nack;
        }

        public void setColor(int color) {
            this.hex = color;
        }
    }

    // kolory itp
    // https://en.wikipedia.org/wiki/ANSI_escape_code
    public final String Gray = this.getColor(0x808080);
    public final String DarkGray = this.getColor(0x404040);
    public final String LightGray = this.getColor(0xd9d9d9);
    public final String Red = this.getColor(0xff0000);
    public final String LightRed = this.getColor(0xff6666);
    public final String Green = this.getColor(0x00ff00);
    public final String LightGreen = this.getColor(0x66ff66);
    public final String Yellow = this.getColor(0xffff00);
    public final String Blue = this.getColor(0x0000ff);
    public final String LightBlue = this.getColor(0x6666ff);
    public final String Purple = this.getColor(0x4b0082);
    public final String Cyan = this.getColor(0x00ffff);
    public final String White = this.getColor(0xffffff);
    public final String Gold = this.getColor(0xffd700);
    public final String Orange = this.getColor(0xffa500);
    public final String Pink = this.getColor(0xffc0cb);
    public final String Brown = this.getColor(0x8b4513);
    public final String Black = this.getColor(0x000000);
    public final String Lavender = this.getColor(0xE6E6FA);
    public final String Orchid = this.getColor(0xDA70D6);
    public final String Violet = this.getColor(0xEE82EE);
    public final String Fuchsia = this.getColor(0xFF00FF);
    public final String Magenta = this.getColor(0xFF00FF);
    public final String MediumOrchid = this.getColor(0xBA55D3);
    public final String MediumPurple = this.getColor(0x9370DB);
    public final String BlueViolet = this.getColor(0x8A2BE2);
    public final String DarkViolet = this.getColor(0x9400D3);
    public final String DarkOrchid = this.getColor(0x9932CC);
    public final String DarkMagenta = this.getColor(0x8B008B);
    public final String Indigo = this.getColor(0x4B0082);
    public final String SlateBlue = this.getColor(0x6A5ACD);
    public final String DarkSlateBlue = this.getColor(0x483D8B);
    public final String MediumSlateBlue = this.getColor(0x7B68EE);

    // Kolory
    public final String DefaultColor = this.ack + "\033[39m" + this.nack;
    public final String DefaultBlack = this.ack + "\033[30m" + this.nack;
    public final String DefaultRed = this.ack + "\033[31m" + this.nack;
    public final String DefaultGreen = this.ack + "\033[32m" + this.nack;
    public final String DefaultYellow = this.ack + "\033[33m" + this.nack;
    public final String DefaultBlue = this.ack + "\033[34m" + this.nack;
    public final String DefaultPurple = this.ack + "\033[35m" + this.nack;
    public final String DefaultCyan = this.ack + "\033[36m" + this.nack;
    public final String DefaultWhite = this.ack + "\033[37m" + this.nack;

    // Kolory tła
    public final String DefaultBackground = this.ack + "\033[49m" + this.nack;
    public final String DefaultBlackBackground = this.ack + "\033[40m" + this.nack;
    public final String DefaultRedBackground = this.ack + "\033[41m" + this.nack;
    public final String DefaultGreenBackground = this.ack + "\033[42m" + this.nack;
    public final String DefaultYellowBackground = this.ack + "\033[43m" + this.nack;
    public final String DefaultBlueBackground = this.ack + "\033[44m" + this.nack;
    public final String DefaultPurpleBackground = this.ack + "\033[45m" + this.nack;
    public final String DefaultCyanBackground = this.ack + "\033[46m" + this.nack;
    public final String DefaultWhiteBackground = this.ack + "\033[47m" + this.nack;

    public final String blinking = this.ack + "\033[05m" + this.nack; // windows powiedziol nie dla psa kielbasa
    public final String bold = this.ack + "\033[01m" + this.nack;
    public final String underline = this.ack + "\033[04m" + this.nack;
    public final String inverted = this.ack + "\033[07m" + this.nack;
    public final String invisible = this.ack + "\033[08m" + this.nack;
    public final String normal = this.ack + "\033[00m" + this.nack;

    public final String test = this.ack + "\033[95m" + this.nack;

    public String getColorlessString(String str) {
        String[] newa = str.split("(?=\\" + this.ack + ")(.*?)(?<=\\" + this.nack + ")");
        return String.join("", newa);
    }

    public String ResetColors = this.sumAnsiStyleCodes(this.normal, this.getBackgroundColor(0x000000),
            this.getColor(0xffffff));

    public String sumAnsiCodes(char endChar, String... codes) {
        String output = new String();
        for (int i = 0; i < codes.length; i++) {
            String code = codes[i];
            code = code.replaceAll(this.ack + "|" + this.nack + "|" + "\\033\\[", "");
            if (i != 0) {

            }
            code = code.substring(0, code.length() - 1);
            output += (i == 0 ? "" : ";") + code;
        }
        return this.ack + "\033[" + output + endChar + this.nack;
    }

    public String sumAnsiStyleCodes(String... codes) {
        return sumAnsiCodes('m', codes);
    }

    public String getColor(int r, int g, int b) {
        if (r > 255)
            r = 255;
        if (g > 255)
            g = 255;
        if (b > 255)
            b = 255;

        if (r < 0)
            r = 0;
        if (g < 0)
            g = 0;
        if (b < 0)
            b = 0;
        return this.ack + "\033[38;2;" + r + ";" + g + ";" + b + "m" + this.nack;
    }

    public String getColor(int hex) {
        int r = (hex >> 16) & 0xff;
        int g = (hex >> 8) & 0xff;
        int b = hex & 0xff;
        return this.getColor(r, g, b);
    }

    public String getBackgroundColor(int r, int g, int b) {
        if (r > 255)
            r = 255;
        if (g > 255)
            g = 255;
        if (b > 255)
            b = 255;

        if (r < 0)
            r = 0;
        if (g < 0)
            g = 0;
        if (b < 0)
            b = 0;
        return this.ack + "\033[48;2;" + r + ";" + g + ";" + b + "m" + this.nack;
    }

    public String getBackgroundColor(int hex) {
        int r = (hex >> 16) & 0xff;
        int g = (hex >> 8) & 0xff;
        int b = hex & 0xff;
        return this.getBackgroundColor(r, g, b);
    }

}