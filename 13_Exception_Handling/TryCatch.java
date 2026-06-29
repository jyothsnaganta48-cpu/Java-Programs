
public class TryCatch {
    public static void main(String[] args) {
        try {
            int result = 10 / 0; 
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error caught: " + e.getMessage());
        }

        System.out.println("Program continues after exception handling.");
    }
}


