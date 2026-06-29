
import java.util.Scanner;

public class SearchingElement {
    public static void main(String[] args) {
        int[] numbers = {15, 30, 45, 60, 75};

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number to search: ");
        int target = scanner.nextInt();

        int foundIndex = -1;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                foundIndex = i;
                break;
            }
        }

        if (foundIndex != -1) {
            System.out.println(target + " found at index " + foundIndex);
        } else {
            System.out.println(target + " not found in the array.");
        }

        scanner.close();
    }
}


