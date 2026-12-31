import java.util.List;
import java.util.function.Consumer;
public class Functional_Interface {
    public static void main(String args[]){
        List<String> list2 = List.of("John", "Kumar");

        // for(Integer number : list2) {
        //     System.out.println(number);
        // }

        //list2.forEach((number) -> System.out.println(number)); // linstead using forEach , lamda expresson is used
        // Consumer<Integer> c =  (Integer number) -> {System.out.println(number);}; //left - Functional interface and right - lamda expression
        // c.accept(20); //accept() is a consumer method
        // list2.forEach(c); //forEach() is a consumer method

        Consumer<String> printExact = word -> System.out.println(word);
        Consumer<String> printUpperCase = word -> System.out.println(word.toUpperCase());
        list2.forEach(printUpperCase.andThen(printExact));

        
        
    }


    
}
