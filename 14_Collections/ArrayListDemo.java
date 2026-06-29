
import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Mango");
        fruits.add("Orange");

        System.out.println("ArrayList: " + fruits);

        System.out.println("Element at index 1: " + fruits.get(1));

        fruits.remove("Banana");
        System.out.println("After removal: " + fruits);

        System.out.println("Size: " + fruits.size());

        System.out.println("Contains 'Mango': " + fruits.contains("Mango"));

        System.out.println("Iterating:");
        for (String fruit : fruits) {
            System.out.println("- " + fruit);
        }
    }
}


