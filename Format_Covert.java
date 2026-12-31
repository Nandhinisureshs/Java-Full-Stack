import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
public class Format_Covert {
    public static void main(String args[]) {
        // DateTimeFormatter indianFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        // LocalDate isDate = LocalDate.parse("10/06/2006", indianFormatter);
        // System.out.println(isDate);

        // System.out.println(isDate.format(indianFormatter));
        // System.out.println(LocalDate.now().minusMonths(2).getDayOfWeek());// check the day of the week two months ago from today

        int maxNumber = Math.max(10,20);//utility function syntax Math.max(a,b) -> returns the maximum number between a and b
        System.out.println(maxNumber);
    }
    
}
