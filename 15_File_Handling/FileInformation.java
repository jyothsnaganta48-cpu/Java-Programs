import java.io.File;

public class FileInformation {
    public static void main(String[] args) {
        File file = new File("FILE PATH");

        if (file.exists()) {
            System.out.println("File name: " + file.getName());
            System.out.println("File path: " + file.getAbsolutePath());
            System.out.println("File size: " + file.length() + " bytes");
            System.out.println("Is file: " + file.isFile());
            System.out.println("Is directory: " + file.isDirectory());
        } else {
            System.out.println("File does not exist.");
        }
    }
}