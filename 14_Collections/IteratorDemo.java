
import java.util.ArrayList;
import java.util.Iterator;

public class IteratorDemo {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);

        Iterator<Integer> iterator = numbers.iterator();

        System.out.println("Iterating through the list:");
        while (iterator.hasNext()) {
            int value = iterator.next();
            System.out.println(value);

            if (value == 20) {
                iterator.remove();
            }
        }

        System.out.println("List after removal: " + numbers);
    }
}


