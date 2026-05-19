public class I_message {
    private String author;
    private String message;
    private int x;
    private int y;
    private int maxX;
    private int maxY;
    private int noLines = 0;
    private int lastNoLines = 0;
    private I_main main;
    private boolean visibility = true;

    public I_message(I_main main, String author, String message, int x, int y, int maxX, int maxY) {
        this.main = main;
        this.author = author;
        this.message = message;
        this.x = x;
        this.y = y;
        this.maxX = maxX;
        this.maxY = maxY;
    }

    public I_message(I_main main, String author, String message, int x, int y) {
        this(main, author, message, x, y, 126, 20);
    }

    public I_message(I_main main, String author, String message) {
        this(main, author, message, 0, 0, 126, 20);
    }

    public void render(int index, boolean clear) {
        if (!visibility)
            return;
        String text = this.author + ": " + this.message;
        String colorless = this.main.inter.getColorlessString(text);
        if (clear) {
            text = text.replaceAll(".", " ");
            text = text + text;
        }

        this.noLines = this.main.inter.getTextLines(colorless, this.maxX);
        if (this.noLines != this.lastNoLines) {
            this.lastNoLines = this.noLines;
            if (I_prog.main.getGuiIndex() == 0)
                this.main.drawMessages();
            else
                this.main.drawGuiMessages();
            return;
        }
        int tmpY = this.y + (clear ? 0 : 0);
        for (int i = 0; i < index; i++) {
            if (I_prog.main.getGuiIndex() == 0)
                tmpY -= this.main.getMessage(i).getNoLines();
            else
                tmpY -= this.main.getGuiMessage(i).getNoLines();
        }
        this.main.inter.setText(this.x,
                tmpY - this.noLines,
                this.maxX,
                this.maxY,
                text);

        // if (clear) {
        // text = text.replaceAll(".", ".");
        // this.main.inter.setText(30, 35 - index,
        // "x: " + this.x + " y: " + (tmpY - this.noLines) + " noLines: " + this.noLines
        // + " lastNoLines: "
        // + this.lastNoLines + " " + text);
        // } else
        // this.main.inter.setText(30, 30 - index,
        // "x: " + this.x + " y: " + (tmpY - this.noLines) + " noLines: " + this.noLines
        // + " lastNoLines: "
        // + this.lastNoLines + " " + text);

    }

    public void render(int index) {
        this.render(index, false);
    }

    public String getAuthor() {
        return this.author;
    }

    public String getMessage() {
        return this.message;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getMaxX() {
        return this.maxX;
    }

    public int getMaxY() {
        return this.maxY;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void addLine() {
        this.noLines++;
    }

    public int getNoLines() {
        return this.noLines;
    }

    public void setVisibility(boolean visibility) {
        this.visibility = visibility;
    }
}
