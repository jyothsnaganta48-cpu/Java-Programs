
public class ParameterizedConstructor {
    String name;
    int age;

    ParameterizedConstructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public static void main(String[] args) {
        ParameterizedConstructor person1 = new ParameterizedConstructor("Ranga", 21);
        ParameterizedConstructor person2 = new ParameterizedConstructor("Sita", 19);

        person1.displayInfo();
        person2.displayInfo();
    }
}


