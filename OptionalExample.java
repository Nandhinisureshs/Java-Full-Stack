import java.util.Map;
import java.util.Optional;

public class OptionalExample {

    static Map<Integer, String> map = Map.of(1, "John", 2, "Kumar");

    public static void main(String args[]) {

        System.out.println(find(1).orElse("Cannot find the User!"));
        System.out.println(find(9).orElse("Cannot find the User!"));

        find(1).ifPresent(name -> System.out.println("Hi" + name));
        find(9).ifPresent(name -> System.out.println("Hi" + name));

        System.out.println(find(1).map(name -> name.toUpperCase()));//map object
        System.out.println(find(8).map(name -> name.toUpperCase()));

        System.out.println(find(8).orElse("Cannot find the User"));
        System.out.println(find(8).orElseGet(() -> "Cannot find the User"));
    }

    public static Optional<String> find(int id) {
        return Optional.ofNullable(map.get(id));//map method
    }
}