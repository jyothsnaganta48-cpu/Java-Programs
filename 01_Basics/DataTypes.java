
public class DataTypes {
    public static void main(String[] args) {
        byte byteVar = 10;            
        short shortVar = 1000;        
        int intVar = 100000;          
        long longVar = 10000000000L;  
        float floatVar = 5.75f;       
        double doubleVar = 19.99;     
        char charVar = 'J';           
        boolean boolVar = true;       

        System.out.println("byte: " + byteVar);
        System.out.println("short: " + shortVar);
        System.out.println("int: " + intVar);
        System.out.println("long: " + longVar);
        System.out.println("float: " + floatVar);
        System.out.println("double: " + doubleVar);
        System.out.println("char: " + charVar);
        System.out.println("boolean: " + boolVar);

        System.out.println("\nSizes (in bytes):");
        System.out.println("byte size: " + Byte.BYTES);
        System.out.println("short size: " + Short.BYTES);
        System.out.println("int size: " + Integer.BYTES);
        System.out.println("long size: " + Long.BYTES);
        System.out.println("float size: " + Float.BYTES);
        System.out.println("double size: " + Double.BYTES);
    }
}


