package src.operators;

/**
 * ============================================
 *  LESSON 2: Comparison & Logical Operators
 * ============================================
 * 
 * Very similar to C++ and JS.
 * KEY DIFFERENCE: Java has NO === (strict equality) like JS.
 * == works on primitives (by value) and objects (by reference).
 */
public class ComparisonLogical {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. COMPARISON (RELATIONAL) OPERATORS
        // ──────────────────────────────────────
        int a = 10, b = 20;

        System.out.println("=== Comparison Operators ===");
        System.out.println("a == b: " + (a == b));  // false
        System.out.println("a != b: " + (a != b));  // true
        System.out.println("a > b:  " + (a > b));   // false
        System.out.println("a < b:  " + (a < b));   // true
        System.out.println("a >= b: " + (a >= b));  // false
        System.out.println("a <= b: " + (a <= b));  // true

        // ──────────────────────────────────────
        // 2. LOGICAL OPERATORS
        // ──────────────────────────────────────
        boolean x = true, y = false;

        System.out.println("\n=== Logical Operators ===");
        System.out.println("x && y:  " + (x && y));   // false (AND)
        System.out.println("x || y:  " + (x || y));   // true  (OR)
        System.out.println("!x:      " + (!x));        // false (NOT)

        // Short-circuit evaluation (same as C++ and JS):
        // && stops if first is false, || stops if first is true
        int num = 0;
        // This is SAFE because && short-circuits:
        if (num != 0 && (10 / num > 2)) {
            System.out.println("This won't execute");
        }

        // ──────────────────────────────────────
        // 3. BITWISE OPERATORS (same as C++)
        // ──────────────────────────────────────
        int m = 0b1010;  // 10 in binary
        int n = 0b1100;  // 12 in binary

        System.out.println("\n=== Bitwise Operators ===");
        System.out.println("m & n  (AND):   " + (m & n));    // 8  (1000)
        System.out.println("m | n  (OR):    " + (m | n));    // 14 (1110)
        System.out.println("m ^ n  (XOR):   " + (m ^ n));    // 6  (0110)
        System.out.println("~m     (NOT):   " + (~m));        // -11
        System.out.println("m << 1 (LEFT):  " + (m << 1));   // 20 (10100)
        System.out.println("m >> 1 (RIGHT): " + (m >> 1));   // 5  (101)
        System.out.println("m >>> 1 (UNSIGNED RIGHT): " + (m >>> 1)); // 5

        // ⚠️ Java has >>> (unsigned right shift) which C++ doesn't have

        // ──────────────────────────────────────
        // 4. TERNARY OPERATOR (same as C++ and JS)
        // ──────────────────────────────────────
        int age = 20;
        String status = (age >= 18) ? "Adult" : "Minor";

        System.out.println("\n=== Ternary Operator ===");
        System.out.println("Age " + age + " is: " + status); // Adult

        int score = 85;
        String grade = (score >= 90) ? "A" :
                       (score >= 80) ? "B" :
                       (score >= 70) ? "C" :
                       (score >= 60) ? "D" : "F";
        System.out.println("Score " + score + " = Grade " + grade); // B

        // ──────────────────────────────────────
        // 5. INSTANCEOF OPERATOR (unique to Java!)
        // ──────────────────────────────────────
        String text = "Hello";
        System.out.println("\n=== instanceof ===");
        System.out.println("text instanceof String: " + (text instanceof String)); // true

        // ──────────────────────────────────────
        // 6. OPERATOR PRECEDENCE (highest → lowest)
        // ──────────────────────────────────────
        /*
         * 1.  ()          Parentheses
         * 2.  ++ --       Unary post
         * 3.  ++ -- + - ! ~ Unary pre
         * 4.  * / %       Multiplicative
         * 5.  + -         Additive
         * 6.  << >> >>>   Shift
         * 7.  < > <= >=   Relational
         * 8.  == !=       Equality
         * 9.  &           Bitwise AND
         * 10. ^           Bitwise XOR
         * 11. |           Bitwise OR
         * 12. &&          Logical AND
         * 13. ||          Logical OR
         * 14. ?:          Ternary
         * 15. = += -= etc Assignment
         * 
         * TIP: When in doubt, use parentheses!
         */

        // Example:
        int result = 2 + 3 * 4;  // 14, not 20 (multiplication first)
        System.out.println("\n2 + 3 * 4 = " + result); // 14
    }
}
