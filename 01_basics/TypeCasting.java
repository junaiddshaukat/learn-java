package src.basics;

/**
 * ============================================
 *  LESSON 5: Type Casting (Type Conversion)
 * ============================================
 * 
 * Two types:
 * 1. Widening (implicit)  - small → big (automatic, safe)
 * 2. Narrowing (explicit) - big → small (manual, may lose data)
 * 
 * C++ equivalent: static_cast<int>(3.14) or (int)3.14
 * JS equivalent:  parseInt("42") or Number("42")
 */
public class TypeCasting {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. WIDENING CASTING (Automatic)
        //    byte → short → int → long → float → double
        // ──────────────────────────────────────
        int myInt = 100;
        long myLong = myInt;       // int → long (automatic)
        float myFloat = myLong;    // long → float (automatic)
        double myDouble = myFloat; // float → double (automatic)

        System.out.println("--- Widening (Automatic) ---");
        System.out.println("int: " + myInt);         // 100
        System.out.println("long: " + myLong);       // 100
        System.out.println("float: " + myFloat);     // 100.0
        System.out.println("double: " + myDouble);   // 100.0

        // ──────────────────────────────────────
        // 2. NARROWING CASTING (Manual)
        //    double → float → long → int → short → byte
        // ──────────────────────────────────────
        double pi = 3.14159;
        int intPi = (int) pi;        // double → int (truncates decimal)
        byte bytePi = (byte) intPi;  // int → byte

        System.out.println("\n--- Narrowing (Manual) ---");
        System.out.println("double: " + pi);       // 3.14159
        System.out.println("int: " + intPi);       // 3 (decimal lost!)
        System.out.println("byte: " + bytePi);     // 3

        // ⚠️ OVERFLOW DANGER with narrowing
        int bigNumber = 300;
        byte smallByte = (byte) bigNumber;
        System.out.println("\n300 as byte: " + smallByte); // 44 (overflow!)

        // ──────────────────────────────────────
        // 3. STRING ↔ NUMBER CONVERSIONS
        // ──────────────────────────────────────
        // String to int (like parseInt in JS, stoi in C++)
        String numStr = "42";
        int parsed = Integer.parseInt(numStr);
        double parsedDouble = Double.parseDouble("3.14");

        // int to String
        String backToStr = String.valueOf(parsed);       // Method 1
        String backToStr2 = Integer.toString(parsed);    // Method 2
        String backToStr3 = parsed + "";                 // Method 3 (concat trick)

        System.out.println("\n--- String ↔ Number ---");
        System.out.println("Parsed int: " + parsed);           // 42
        System.out.println("Parsed double: " + parsedDouble);  // 3.14
        System.out.println("Back to string: " + backToStr);    // "42"

        // ──────────────────────────────────────
        // 4. CHAR ↔ INT CONVERSIONS
        // ──────────────────────────────────────
        char letter = 'A';
        int ascii = letter;              // char → int (automatic, gives ASCII)
        char fromAscii = (char) 66;      // int → char (manual)

        System.out.println("\n--- Char ↔ Int ---");
        System.out.println("'A' as int: " + ascii);         // 65
        System.out.println("66 as char: " + fromAscii);     // B
    }
}
