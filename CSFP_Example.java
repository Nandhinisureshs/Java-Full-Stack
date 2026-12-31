
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.Predicate;

public class CSFP_Example {
    public static void main(String args[]) {

        // Consumer
        Consumer<String> consumer = (String name) -> {
            System.out.println("Welcome, " + name + "!");
        };

        // Supplier
        Supplier<String> supplier = () -> "M. Kumarasamy College of Engineering";

        // Function
        Function<String, Integer> function = (String word) -> word.length();

        // Predicate
        Predicate<Integer> predicate = (Integer number) -> number % 2 == 0;


        // Method calling

        String name = "Nandhini";

        consumer.accept(name);

        String college = supplier.get();
        System.out.println(college);

        Integer length = function.apply("Java");
        System.out.println(length);

        boolean result = predicate.test(10);
        System.out.println(result);
    }
}
