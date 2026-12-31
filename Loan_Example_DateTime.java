
import java.time.*;
import java.time.temporal.ChronoUnit;

public class Loan_Example_DateTime {
    public static void main(String[] args) {

        double initialAmount = 100;
        LocalDate today = LocalDate.now();
        LocalDate dueDate = today.plusDays(10);
        LocalDate returnDate = today.plusDays(15);

        double interestRate = 0.01D;
        int interestDays = (int) ChronoUnit.DAYS.between(dueDate, returnDate);
        double totalAmount = initialAmount + (interestDays * interestRate * initialAmount);
        System.out.println(totalAmount);
        

        // double amount = 10000;
        // double interestRate = 2;

        // LocalDate dueDate = LocalDate.of(2027, 1, 10);
        // LocalDate returnDate = LocalDate.of(2027, 1, 14);

        // long days = returnDate.toEpochDay() - dueDate.toEpochDay();

        // double interest = amount * interestRate * days / 100;

        // double total = amount + interest;

        // System.out.println("Due Date: " + dueDate);
        // System.out.println("Return Date: " + returnDate);
        // System.out.println("Late Days: " + days);
        // System.out.println("Interest: " + interest);
        // System.out.println("Total Amount: " + total);
    }
}

