
class Person {
    String name = "Unknown Person";

    Person() {
        System.out.println("Person constructor called.");
    }

    void display() {
        System.out.println("This is the Person class.");
    }
}

class Student extends Person {
    String name = "Student Name";

    Student() {
        super(); 
        System.out.println("Student constructor called.");
    }

    @Override
    void display() {
        super.display(); 
        System.out.println("This is the Student class.");
        System.out.println("Parent's name field: " + super.name);
        System.out.println("Child's name field: " + this.name);
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Student student = new Student();
        student.display();
    }
}


