
public class MethodParameters {
    public static void main(String[] args) {
        greetUser("Ranga");
        printSum(10, 20);
    }

    static void greetUser(String name) {
        System.out.println("Hello, " + name + "!");
    }

    static void printSum(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }
}


