
class Grandparent {
    void showGrandparent() {
        System.out.println("This is the Grandparent class.");
    }
}

class Parent extends Grandparent {
    void showParent() {
        System.out.println("This is the Parent class.");
    }
}

class Child extends Parent {
    void showChild() {
        System.out.println("This is the Child class.");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Child child = new Child();

        child.showGrandparent();
        child.showParent();
        child.showChild();
    }
}


