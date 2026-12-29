
class Animal {
    public void eat() {
        System.out.println("Animal is eating");
    }
}

class Fish extends Animal {
    public void swim() {
        System.out.println("Swimming");
    }
}

class Duck extends Animal {
    public void walk() {
        System.out.println("Duck is walking");
    }
}

public class Inheritance
 {
    public static void main(String[] args) {

        Animal animal = new Animal();
        animal.eat();

        Fish fish = new Fish();
        fish.eat();
        fish.swim();

        Duck duck = new Duck();
        duck.eat();
        duck.walk();
    }
}
