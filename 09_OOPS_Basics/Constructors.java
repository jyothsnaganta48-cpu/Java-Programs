
public class Constructors {
    String message;

    Constructors() {
        message = "This object was created using a default constructor.";
    }

    public static void main(String[] args) {
        Constructors obj = new Constructors();
        System.out.println(obj.message);
    }
}


