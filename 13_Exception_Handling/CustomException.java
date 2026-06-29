
class InsufficientBalanceException extends Exception {
    InsufficientBalanceException(String message) {
        super(message); 
    }
}

public class CustomException {
    public static void main(String[] args) {
        try {
            withdraw(5000, 2000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Custom Exception caught: " + e.getMessage());
        }
    }

    static void withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance for this withdrawal.");
        }
        System.out.println("Withdrawal successful. Remaining balance: " + (balance - amount));
    }
}


