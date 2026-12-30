
package Family_tree;

class Grandparent {
    String name = "Ravi";
}

class Parent extends Grandparent {
    String fatherName = "Kumar";
    String motherName = "Meena";

    void showParents() {
        System.out.println("Father: " + fatherName);
        System.out.println("Mother: " + motherName);
    }
}

class Child extends Parent {
    String childName = "Arun";
    String brother = "Ajay";
    String sister = "Priya";

    void showChildren() {
        System.out.println("Children: " + childName);
    }

    void showSiblings() {
        System.out.println("Brother: " + brother);
        System.out.println("Sister: " + sister);
    }
}

public class FamilyTree {

    public static void main(String[] args) {
        try {
            Child child = new Child();

            System.out.println("Person");
            child.showParents();
            child.showChildren();
            child.showSiblings();

        } catch (Exception e) {
            System.out.println("Error");
        }
    }
}
