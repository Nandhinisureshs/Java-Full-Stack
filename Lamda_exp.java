import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

interface Printer{
    void print(String message);

    default void printAgain(String message){
        System.out.println(message);
    }
}

public class Lamda_exp {
    public static void main(String args[]) {
        greet((String meaasge) -> {System.out.println(meaasge);}); // lamba expression syntax
        greet(message -> System.out.println(message)); 
        
    }
    public static void greet(Printer printer){
        printer.print("Hello World!");
    }
    
}
