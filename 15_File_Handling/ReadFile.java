import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("FILE PATH"))) {
            String line;
            System.out.println("File content:");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file. " +
                    "Make sure 'sample.txt' exists.");
            e.printStackTrace();
        }
    }
}