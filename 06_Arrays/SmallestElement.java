
public class SmallestElement {
    public static void main(String[] args) {
        int[] numbers = {23, 67, 12, 89, 45};

        int smallest = numbers[0]; 

        for (int num : numbers) {
            if (num < smallest) {
                smallest = num;
            }
        }

        System.out.println("Smallest element: " + smallest);
    }
}


