
public class StringCreation {
    public static void main(String[] args) {
        String str1 = "Hello Java";

        String str2 = new String("Hello Java");

        char[] charArray = {'J', 'a', 'v', 'a'};
        String str3 = new String(charArray);

        System.out.println("str1: " + str1);
        System.out.println("str2: " + str2);
        System.out.println("str3: " + str3);

        System.out.println("str1 == str2 (reference): " + (str1 == str2));
        System.out.println("str1.equals(str2) (content): " + str1.equals(str2));
    }
}


