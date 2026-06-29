
import java.util.Scanner;

public class RemoveSpaces {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = scanner.nextLine();

        String noSpaces = text.replaceAll("\\s+", "");

        System.out.println("Original: " + text);
        System.out.println("Without spaces: " + noSpaces);

        scanner.close();
    }
}


