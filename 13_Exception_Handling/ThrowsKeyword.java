
import java.io.IOException;

public class ThrowsKeyword {
    public static void main(String[] args) {
        try {
            readFile();
        } catch (IOException e) {
            System.out.println("Exception caught in main: " + e.getMessage());
        }
    }

    static void readFile() throws IOException {
        throw new IOException("File not found.");
    }
}


