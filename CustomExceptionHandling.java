
class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class Wallet {
    private int balance;

    public Wallet(int balance) {
        this.balance = balance;
    }

    public void pay(int amount) throws InsufficientBalanceException {

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be less than zero");
        }
        else if (amount > balance) {
            throw new InsufficientBalanceException("Amount is greater than the balance");
        }

        balance -= amount;
        System.out.println("Payment successful!");
        System.out.println("Remaining balance: " + balance);
    }
}

public class CustomExceptionHandling {

    public static void main(String[] args) {

        try {
            Wallet wallet = new Wallet(200);
            wallet.pay(400);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
