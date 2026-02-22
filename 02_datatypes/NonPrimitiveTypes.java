package src.datatypes;

/**
 * ============================================
 *  LESSON 2: Non-Primitive (Reference) Types
 * ============================================
 * 
 * Non-primitive types are OBJECTS stored on the heap.
 * They are like JS objects — passed by reference, can be null.
 * 
 * KEY DIFFERENCE:
 * - Primitives:     stored on stack, hold actual value
 * - Non-primitives: stored on heap, variable holds a REFERENCE (like pointers)
 * 
 * Common non-primitive types:
 *   String, Arrays, Classes, Interfaces, Enums
 */
public class NonPrimitiveTypes {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. STRING (most used non-primitive)
        // ──────────────────────────────────────
        String name = "Junaid";              // String literal
        String greeting = new String("Hi");  // String object (avoid this)
        String empty = "";                   // Empty string
        String nothing = null;               // No object (like nullptr in C++)

        System.out.println("=== Strings ===");
        System.out.println("Name: " + name);
        System.out.println("Length: " + name.length());   // 6
        System.out.println("Upper: " + name.toUpperCase());

        // ⚠️ Strings are IMMUTABLE in Java (like JS, unlike C++)
        // Every "modification" creates a new String object
        String modified = name.replace("J", "j");
        System.out.println("Original: " + name);       // Still "Junaid"
        System.out.println("Modified: " + modified);    // "junaid"

        // ──────────────────────────────────────
        // 2. WRAPPER CLASSES (Primitive → Object)
        // ──────────────────────────────────────
        // Each primitive has an object wrapper:
        //   int → Integer, double → Double, char → Character, etc.

        Integer intObj = 42;           // Autoboxing: int → Integer
        int intPrim = intObj;          // Unboxing: Integer → int
        Double doubleObj = 3.14;
        Boolean boolObj = true;

        System.out.println("\n=== Wrapper Classes ===");
        System.out.println("Integer object: " + intObj);
        System.out.println("Max int value: " + Integer.MAX_VALUE);
        System.out.println("Min int value: " + Integer.MIN_VALUE);

        // Why use wrappers? Collections can't hold primitives:
        // ArrayList<int> list;      // ❌ ERROR
        // ArrayList<Integer> list;  // ✅ Works

        // ──────────────────────────────────────
        // 3. ARRAYS
        // ──────────────────────────────────────
        int[] numbers = {1, 2, 3, 4, 5};     // Array literal
        String[] fruits = new String[3];       // Empty array of size 3
        fruits[0] = "Apple";
        fruits[1] = "Banana";
        fruits[2] = "Cherry";

        System.out.println("\n=== Arrays ===");
        System.out.println("First number: " + numbers[0]);
        System.out.println("Array length: " + numbers.length); // Note: .length not .length()
        System.out.println("Fruits: " + java.util.Arrays.toString(fruits));

        // ──────────────────────────────────────
        // 4. NULL - The "no object" value
        // ──────────────────────────────────────
        String nullStr = null;
        // System.out.println(nullStr.length()); // ❌ NullPointerException!

        // Check for null before using
        if (nullStr != null) {
            System.out.println(nullStr.length());
        } else {
            System.out.println("\n=== Null ===");
            System.out.println("nullStr is null!");
        }

        // ⚠️ Primitives CANNOT be null:
        // int x = null;  // ❌ ERROR
        // Integer x = null;  // ✅ OK (it's an object)

        // ──────────────────────────────────────
        // 5. PRIMITIVE vs NON-PRIMITIVE COMPARISON
        // ──────────────────────────────────────
        System.out.println("\n=== Comparison ===");

        // Primitives: compared by VALUE
        int a = 10, b = 10;
        System.out.println("a == b: " + (a == b)); // true ✅

        // Objects: == compares REFERENCE, .equals() compares VALUE
        String s1 = new String("Hello");
        String s2 = new String("Hello");
        System.out.println("s1 == s2: " + (s1 == s2));          // false ❌ (different objects)
        System.out.println("s1.equals(s2): " + s1.equals(s2));  // true ✅  (same content)

        // ⚠️ This is the #1 Java gotcha for beginners!
        // ALWAYS use .equals() to compare strings, not ==
    }
}
