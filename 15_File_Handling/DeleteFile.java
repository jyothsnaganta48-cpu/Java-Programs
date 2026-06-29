import java.io.File;

public class DeleteFile {
    public static void main(String[] args) {
        File file = new File("FILE PATH");

        if (file.delete()) {
            System.out.println("File deleted successfully.");
        } else {
            System.out.println("File deletion failed or file does not exist.");
        }
    }
}