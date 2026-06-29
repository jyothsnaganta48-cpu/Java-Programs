
import java.util.HashSet;

public class HashSetDemo {
    public static void main(String[] args) {
        HashSet<Integer> numbers = new HashSet<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(10); 

        System.out.println("HashSet: " + numbers);
        System.out.println("Size: " + numbers.size());

        System.out.println("Contains 20: " + numbers.contains(20));

        numbers.remove(20);
        System.out.println("After removal: " + numbers);
    }
}


