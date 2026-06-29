
import java.util.ArrayList;
import java.util.Collections;

public class SortingCollections {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);

        System.out.println("Before sorting: " + numbers);

        Collections.sort(numbers);
        System.out.println("After sorting (ascending): " + numbers);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("After sorting (descending): " + numbers);

        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
    }
}


