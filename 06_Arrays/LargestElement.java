
public class LargestElement {
    public static void main(String[] args) {
        int[] numbers = {23, 67, 12, 89, 45};

        int largest = numbers[0]; 

        for (int num : numbers) {
            if (num > largest) {
                largest = num;
            }
        }

        System.out.println("Largest element: " + largest);
    }
}


