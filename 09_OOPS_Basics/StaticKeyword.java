public class StaticKeyword {
    static int count = 0;

    String name;

    StaticKeyword(String name) {
        this.name = name;
        count++; 
    }

    static void displayCount() {
        System.out.println("Total objects created: " + count);
    }

    public static void main(String[] args) {
        new StaticKeyword("Object1");
        new StaticKeyword("Object2");
        new StaticKeyword("Object3");

        StaticKeyword.displayCount();
    }
}