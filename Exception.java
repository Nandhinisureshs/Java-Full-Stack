
class ThrowException {
    public static void main(String[] args) {
        try {
            int result = divide(10, 0);
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static int divide(int a, int b) throws ArithmeticException {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }
}

class Wallet {
    private int balance;

    public Wallet(int balance) {
        this.balance = balance;
    }

    public void pay(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be less than zero");
        }
        balance -= amount;
    }
}

public class Exception {
    public static void main(String[] args) {
        try {
            Wallet wallet = new Wallet(200);
            wallet.pay(-300);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
