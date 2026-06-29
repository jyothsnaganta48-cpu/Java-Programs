
public class TypeCasting {
    public static void main(String[] args) {
        int intValue = 100;
        double doubleValue = intValue; 
        System.out.println("Implicit Casting: int " + intValue + " -> double " + doubleValue);

        double price = 99.99;
        int roundedPrice = (int) price; 
        System.out.println("Explicit Casting: double " + price + " -> int " + roundedPrice);

        char letter = 'A';
        int asciiValue = letter;
        System.out.println("Char 'A' to int (ASCII): " + asciiValue);

        int number = 66;
        char ch = (char) number;
        System.out.println("Int 66 to char: " + ch);
    }
}


