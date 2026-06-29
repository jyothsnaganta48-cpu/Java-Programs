
public class ClassAndObject {
    String name;
    int age;

    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        ClassAndObject student = new ClassAndObject();

        student.name = "Ranga";
        student.age = 21;

        student.displayInfo();
    }
}


