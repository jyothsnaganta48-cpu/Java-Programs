
public class ReturnTypeMethods {
    public static void main(String[] args) {
        int result = addNumbers(15, 25);
        System.out.println("Sum returned: " + result);

        boolean isEven = checkEven(10);
        System.out.println("Is 10 even? " + isEven);
    }

    static int addNumbers(int a, int b) {
        return a + b;
    }

    static boolean checkEven(int number) {
        return number % 2 == 0;
    }
}


