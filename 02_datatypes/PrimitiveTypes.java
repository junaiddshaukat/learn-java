package src.datatypes;

/**
 * ============================================
 *  LESSON 1: Primitive Data Types
 * ============================================
 * 
 * Java has exactly 8 primitive types.
 * Unlike JS (where everything can be anything), Java is strict.
 * Unlike C++ (which has unsigned types), Java has NO unsigned types.
 * 
 * ┌──────────┬────────┬──────────────────────────────────┬─────────────────┐
 * │ Type     │ Size   │ Range                            │ Default Value   │
 * ├──────────┼────────┼──────────────────────────────────┼─────────────────┤
 * │ byte     │ 1 byte │ -128 to 127                      │ 0               │
 * │ short    │ 2 byte │ -32,768 to 32,767                │ 0               │
 * │ int      │ 4 byte │ -2.1B to 2.1B                    │ 0               │
 * │ long     │ 8 byte │ -9.2Q to 9.2Q                    │ 0L              │
 * │ float    │ 4 byte │ ±3.4E38 (6-7 decimal digits)     │ 0.0f            │
 * │ double   │ 8 byte │ ±1.7E308 (15 decimal digits)     │ 0.0d            │
 * │ char     │ 2 byte │ '\u0000' to '\uffff' (0-65535)   │ '\u0000'        │
 * │ boolean  │ 1 bit  │ true / false                     │ false           │
 * └──────────┴────────┴──────────────────────────────────┴─────────────────┘
 */
public class PrimitiveTypes {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // INTEGER TYPES
        // ──────────────────────────────────────

        byte myByte = 127;                    // Tiny numbers (saves memory)
        short myShort = 32_767;               // _ for readability (Java 7+)
        int myInt = 2_147_483_647;            // Most common integer type
        long myLong = 9_223_372_036_854_775_807L; // Note the 'L' suffix!

        System.out.println("=== Integer Types ===");
        System.out.println("byte:  " + myByte + "  (size: " + Byte.SIZE + " bits)");
        System.out.println("short: " + myShort + " (size: " + Short.SIZE + " bits)");
        System.out.println("int:   " + myInt + " (size: " + Integer.SIZE + " bits)");
        System.out.println("long:  " + myLong + " (size: " + Long.SIZE + " bits)");

        // ──────────────────────────────────────
        // FLOATING-POINT TYPES
        // ──────────────────────────────────────

        float myFloat = 3.14f;                // Note the 'f' suffix!
        double myDouble = 3.14159265358979;   // Default decimal type

        System.out.println("\n=== Floating-Point Types ===");
        System.out.println("float:  " + myFloat + "  (size: " + Float.SIZE + " bits)");
        System.out.println("double: " + myDouble + " (size: " + Double.SIZE + " bits)");

        // ⚠️ PRECISION ISSUE (same as JS!)
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2)); // 0.30000000000000004

        // ──────────────────────────────────────
        // CHARACTER TYPE
        // ──────────────────────────────────────

        char letter = 'A';
        char unicode = '\u0041';   // Unicode for 'A'
        char number = 65;          // ASCII value for 'A'

        System.out.println("\n=== Char Type ===");
        System.out.println("letter:  " + letter);     // A
        System.out.println("unicode: " + unicode);    // A
        System.out.println("number:  " + number);     // A

        // ⚠️ In Java, char is 2 bytes (Unicode), not 1 byte like C++

        // ──────────────────────────────────────
        // BOOLEAN TYPE
        // ──────────────────────────────────────

        boolean isJavaFun = true;
        boolean isCppEasier = false;

        System.out.println("\n=== Boolean Type ===");
        System.out.println("isJavaFun: " + isJavaFun);     // true
        System.out.println("isCppEasier: " + isCppEasier); // false

        // ⚠️ Unlike C++, you CANNOT use 0/1 as boolean:
        // boolean test = 1;   // ❌ ERROR in Java
        // boolean test = 0;   // ❌ ERROR in Java
        // if (1) { }          // ❌ ERROR in Java (works in C++!)

        // ──────────────────────────────────────
        // NUMBER LITERALS
        // ──────────────────────────────────────
        int decimal = 100;         // Decimal (base 10)
        int binary = 0b1100100;    // Binary (base 2) - prefix 0b
        int octal = 0144;          // Octal (base 8) - prefix 0
        int hex = 0x64;            // Hex (base 16) - prefix 0x

        System.out.println("\n=== Number Literals (all represent 100) ===");
        System.out.println("Decimal: " + decimal);
        System.out.println("Binary:  " + binary);
        System.out.println("Octal:   " + octal);
        System.out.println("Hex:     " + hex);
    }
}
