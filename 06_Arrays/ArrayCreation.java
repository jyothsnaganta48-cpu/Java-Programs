
public class ArrayCreation {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30, 40, 50};

        String[] names = new String[3];
        names[0] = "Alice";
        names[1] = "Bob";
        names[2] = "Charlie";

        System.out.println("Numbers array:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }

        System.out.println("\nNames array:");
        for (String name : names) {
            System.out.print(name + " ");
        }
        System.out.println();
    }
}


