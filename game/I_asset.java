import java.io.File;

public abstract class I_asset {
    private String filename;
    private File file;

    public I_asset(String filename) {
        this.filename = filename;
        this.file = new File(filename);
    }

    public String getFilename() {
        return filename;
    }

    public File getFile() {
        return file;
    }
}
