
// Method overloading

class polymorphism {

    public int add(int a, int b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class Methodloading {

    public static void main(String[] args) {

        polymorphism poly = new polymorphism();

        System.out.println(poly.add(10, 20));

        System.out.println(poly.add(10, 20, 30));
    }
}
