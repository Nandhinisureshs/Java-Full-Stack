import java.util.*;

public class Garbage {
     static class Student {
         private String name;

         Student(String name) {
             this.name = name;
         }
     }

    public static void main(String args[]){
        Student a = new Student("A");
        Student b = new Student("B");
        a = b;
        b = null;

    }
}
    

