package src.basics;

/**
 * ============================================
 *  LESSON 3: Variables in Java
 * ============================================
 * 
 * KEY DIFFERENCES FROM C++/JS:
 * - Java is STRICTLY typed (like C++, unlike JS's let/const)
 * - No unsigned types (unlike C++)
 * - No var keyword for primitives (Java 10+ has 'var' for local vars)
 * - Variables MUST be initialized before use
 * - No global variables — everything is inside a class
 */
public class Variables {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. DECLARING VARIABLES
        // ──────────────────────────────────────
        int number;           // Declaration (no value yet)
        number = 10;          // Assignment
        int age = 25;         // Declaration + Assignment (preferred)

        // ──────────────────────────────────────
        // 2. CONSTANTS (like const in JS, const in C++)
        // ──────────────────────────────────────
        final double PI = 3.14159;       // 'final' = cannot be reassigned
        final String GREETING = "Hello"; // Convention: UPPER_SNAKE_CASE
        // PI = 3.14;  // ❌ ERROR: cannot assign a value to final variable

        // ──────────────────────────────────────
        // 3. VARIABLE NAMING RULES
        // ──────────────────────────────────────
        int myAge = 25;          // ✅ camelCase (preferred)
        int _temp = 10;          // ✅ can start with underscore
        int $price = 100;        // ✅ can start with $ (but don't)
        // int 2fast = 5;        // ❌ cannot start with a number
        // int my-var = 5;       // ❌ no hyphens
        // int class = 5;        // ❌ cannot use reserved keywords

        // ──────────────────────────────────────
        // 4. var KEYWORD (Java 10+)
        // ──────────────────────────────────────
        // Similar to auto in C++ or let in JS, but Java infers the type
        var message = "Hello";   // Compiler infers: String
        var count = 42;          // Compiler infers: int
        var price = 9.99;        // Compiler infers: double

        // ──────────────────────────────────────
        // 5. VARIABLE SCOPES
        // ──────────────────────────────────────
        // Local variables: declared inside methods (like here)
        // Instance variables: declared in class, outside methods
        // Static/Class variables: declared with 'static' keyword
        // (We'll cover instance & static in OOP section)

        System.out.println("age = " + age);
        System.out.println("PI = " + PI);
        System.out.println("message = " + message);
        System.out.println("count = " + count);
    }
}
