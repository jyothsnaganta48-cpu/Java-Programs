
public class ThisKeyword {
    String name;
    int age;

    ThisKeyword(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + this.name + ", Age: " + this.age);
    }

    public static void main(String[] args) {
        ThisKeyword obj = new ThisKeyword("Ranga", 21);
        obj.display();
    }
}


