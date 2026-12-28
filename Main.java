import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        /*Data types
        boolean isActive = true;
        char initial = 'R';
        byte age = 30;
        short numberOfStudents = 1000;
        int price = 100;
        long population = 7800000000L;
        float PI = 3.14F;
        double number = 2233.555D;
        System.out.println(isActive); 
        System.out.println(initial);
        System.out.println(age);
        System.out.println(numberOfStudents);
        System.out.println(price);
        System.out.println(population);
        System.out.println(PI);*/


        //String and Array (reference data types)
        String studentName = "Rohit";
        System.out.println(studentName);
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println(Arrays.toString(numbers));

        //LinkedList
        LinkedList<Integer> studentList = new LinkedList<>();
        studentList.add(1);
        studentList.add(2);
        studentList.add(3);
        studentList.addFirst(4);
        studentList.remove(3);
        Collections.reverse(studentList);
        System.out.println(studentList);

        //Stack
        Stack<Integer> stack = new Stack<>();
        stack.push(studentList.removeFirst());
        stack.push(studentList.removeFirst());
        stack.push(studentList.removeFirst());

        LinkedList<Integer> reverse = new LinkedList<>();
        reverse.addLast(stack.pop());
        reverse.addLast(stack.pop());
        reverse.addLast(stack.pop());
        System.out.println(reverse);

        //Operators
        //Arithmetic Operators
        int num1 = 45;
        int num2 = 10;
        float num3 = 6;//Implicit type casting
        System.out.println((float)(num1/num2));//Explicit type casting

        //Assignment Operators
        int x = 10;
        int y = 20;
        System.out.println(x > y);//boolean expression

        //Ternary Operator
        int mark = 56;
        if(mark >= 35){
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }   
        String result = (mark >= 35) ? "Pass" : "Fail"; 

        //for loop
        for(int i=0;i<10;i++){
            System.out.println(i);
        }
        //while loop
        while(mark < 80){
            System.out.println(mark);
        }
        // for each loop
        for(String name : new String[]{"Rohit", "Rahul", "Ramesh"}){
            System.out.println(name);
        }
         
        //class and object
        School h1 = new School("Rohit", 50); // parameterized constructor
        System.out.println(h1.getNumerOfStudents());
        h1.benchavailable();
        h1.benchnotavailable();

       


    }
    
}


