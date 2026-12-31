import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class Data_time {
    public static void main(String args[]) {
        LocalDate today = LocalDate.now(); // today date
        System.out.println(today.plusDays(1)); // tomorrow day
        System.out.println(today.minusDays(1)); // yesterday day

        System.out.println(today.getDayOfWeek()); // day of the week
        System.out.println(today.getDayOfMonth()); // day of the month
        System.out.println(today.getDayOfYear()); // day of the year

        // LocalDate birthday = LocalDate.of(2006, 6, 10); // birthday date
        // System.out.println(birthday.getDayOfWeek()); // birthday day of the week

        LocalDate myBirthday = LocalDate.of(2006, 6, 10); // birthday date
        LocalDate myFriendBrithday = LocalDate.of(2005, 3, 24); // friend's birthday date
        System.out.println(myBirthday.isAfter(myFriendBrithday)); // check if my birthday is after my friend's birthday
        System.out.println(ChronoUnit.DAYS.between(myFriendBrithday, myBirthday)); // check the number of days between my birthday and my friend's birthday


    }
    
}
