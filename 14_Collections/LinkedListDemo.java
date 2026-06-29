
import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();

        tasks.add("Write code");
        tasks.add("Test code");
        tasks.add("Deploy code");

        tasks.addFirst("Plan project");
        tasks.addLast("Celebrate launch");

        System.out.println("LinkedList: " + tasks);

        tasks.removeFirst();
        tasks.removeLast();
        System.out.println("After removing first and last: " + tasks);

        System.out.println("First element: " + tasks.getFirst());
        System.out.println("Last element: " + tasks.getLast());
    }
}


