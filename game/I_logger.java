import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class I_logger {
    private String logDirectory = "./logs";
    private long programStartTime = System.currentTimeMillis();
    private File logFile;
    private FileWriter writer;
    private String format = "[ %s ] ( %s ): %s";

    public I_logger() {
        if (!new File(logDirectory).exists()) {
            new File(logDirectory).mkdir();
        }
        // format: log_YYYY-MM-DD_HH-MM-SS.txt
        String logFileName = "log_" + getFormatedDate() + "_" + getFormatedTime() + ".txt";
        logFile = new File(logDirectory + "/" + logFileName);
        try {
            writer = new FileWriter(logFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        this.log("Logger initialized, Current time: " + getFormatedTime() + " " + getFormatedDate());
    }

    public void log(String text) {
        // String callers = "";
        // for (int i = Thread.currentThread().getStackTrace().length; i > 0; i--) {
        // callers += (i == Thread.currentThread().getStackTrace().length ? "" : ".")
        // + Thread.currentThread().getStackTrace()[i - 1].getClassName();
        // }

        String callers = Thread.currentThread().getStackTrace()[2].getClassName();
        String method = Thread.currentThread().getStackTrace()[2].getMethodName();
        String file = Thread.currentThread().getStackTrace()[2].getFileName();
        String line = Thread.currentThread().getStackTrace()[2].getLineNumber() + "";
        callers += "." + method + "(" + file + ":" + line + ")";
        String logText = String.format("LOG: " + format, getRuntime() / 1000.0f + "", callers,
                text);
        try {
            writer.write(logText + "\n");
            writer.flush();
        } catch (IOException e) {
            error("Couldn't write to log file" + e.getMessage());
            e.printStackTrace();
        }
    }

    public void error(String text) {
        String callers = Thread.currentThread().getStackTrace()[2].getClassName();
        String method = Thread.currentThread().getStackTrace()[2].getMethodName();
        String file = Thread.currentThread().getStackTrace()[2].getFileName();
        String line = Thread.currentThread().getStackTrace()[2].getLineNumber() + "";
        callers += "." + method + "(" + file + ":" + line + ")";
        String logText = String.format("ERROR: " + format, getRuntime() / 1000.0f + "", callers,
                text);
        try {
            writer.write(logText + "\n");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void info(String text) {
        String callers = Thread.currentThread().getStackTrace()[2].getClassName();
        String method = Thread.currentThread().getStackTrace()[2].getMethodName();
        String file = Thread.currentThread().getStackTrace()[2].getFileName();
        String line = Thread.currentThread().getStackTrace()[2].getLineNumber() + "";
        callers += "." + method + "(" + file + ":" + line + ")";
        String logText = String.format("INFO: " + format, getRuntime() / 1000.0f + "", callers,
                text);
        try {
            writer.write(logText + "\n");
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getFormatedTime() {
        long millis = System.currentTimeMillis() % 1000;
        long seconds = (System.currentTimeMillis() / 1000) % 60;
        long minutes = (System.currentTimeMillis() / (1000 * 60)) % 60;
        long hours = (System.currentTimeMillis() / (1000 * 60 * 60)) % 24;
        return String.format("%02d-%02d-%02d-%03d", hours, minutes, seconds, millis);
    }

    public String getFormatedDate() {
        LocalDate currentDate = LocalDate.now();
        return currentDate.toString();
    }

    public long getRuntime() {
        return System.currentTimeMillis() - programStartTime;
    }
}
