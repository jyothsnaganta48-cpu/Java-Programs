
public class StringMethods {
    public static void main(String[] args) {
        String text = "  Hello Java World  ";

        System.out.println("Original: '" + text + "'");
        System.out.println("Length: " + text.length());
        System.out.println("Trimmed: '" + text.trim() + "'");
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Contains 'Java': " + text.contains("Java"));
        System.out.println("Replace 'Java' with 'Python': " + text.replace("Java", "Python"));
        System.out.println("Substring(2, 7): " + text.substring(2, 7));
        System.out.println("Index of 'Java': " + text.indexOf("Java"));
        System.out.println("Char at index 2: " + text.charAt(2));
        System.out.println("Split by space: " + java.util.Arrays.toString(text.trim().split(" ")));
    }
}


