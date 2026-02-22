package datatypes;

public class PrimitiveDataTypes {
    public static void main(String[] args) {
        // Primitive Data Types with examples and sizes
        
        byte byteVar = 127;
        System.out.println("byte: " + byteVar + " (size: " + Byte.SIZE + " bits)");
        
        short shortVar = 32767;
        System.out.println("short: " + shortVar + " (size: " + Short.SIZE + " bits)");
        
        int intVar = 2147483647;
        System.out.println("int: " + intVar + " (size: " + Integer.SIZE + " bits)");
        
        long longVar = 9223372036854775807L;
        System.out.println("long: " + longVar + " (size: " + Long.SIZE + " bits)");
        
        float floatVar = 3.14f;
        System.out.println("float: " + floatVar + " (size: " + Float.SIZE + " bits)");
        
        double doubleVar = 3.14159265359;
        System.out.println("double: " + doubleVar + " (size: " + Double.SIZE + " bits)");
        
        boolean booleanVar = true;
        System.out.println("boolean: " + booleanVar + " (size: varies)");
        
        char charVar = 'A';
        System.out.println("char: " + charVar + " (size: " + Character.SIZE + " bits)");
    }
}
