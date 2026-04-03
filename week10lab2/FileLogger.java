import java.io.File;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Date;

public class FileLogger {

    public static void writeLog(String filename, String message) {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new File(filename));
            writer.println(new Date() + ": " + message);
            writer.flush();

            throw new RuntimeException("Simulated write error");

        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());
            // The "finally" clause matters for resource management because it
            // guarantees that the writer is closed and system resources are
            // released regardless of whether an exception was thrown or not.
        } finally {
            if (writer != null) {
                writer.close();
            }
            System.out.println("Logger closed.");
        }
    }

    public static void main(String[] args) {
        try {
            writeLog("log.txt", "System startup");
        } catch (RuntimeException e) {
            System.out.println("Caught in main: " + e.getMessage());
        }
    }
}