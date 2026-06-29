
import java.util.HashMap;

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, Integer> studentMarks = new HashMap<>();

        studentMarks.put("Ranga", 95);
        studentMarks.put("Sita", 88);
        studentMarks.put("Ravi", 76);

        System.out.println("HashMap: " + studentMarks);

        System.out.println("Ranga's marks: " + studentMarks.get("Ranga"));

        System.out.println("Contains key 'Sita': " + studentMarks.containsKey("Sita"));

        studentMarks.remove("Ravi");
        System.out.println("After removal: " + studentMarks);

        System.out.println("Iterating:");
        for (String key : studentMarks.keySet()) {
            System.out.println(key + " -> " + studentMarks.get(key));
        }
    }
}


