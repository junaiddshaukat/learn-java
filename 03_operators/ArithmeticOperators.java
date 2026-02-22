package src.operators;

/**
 * ============================================
 *  LESSON 1: Arithmetic & Assignment Operators
 * ============================================
 * 
 * Almost identical to C++ and JS. The biggest gotcha:
 * Integer division in Java truncates (like C++, unlike JS).
 *   Java/C++: 7 / 2 = 3
 *   JS:       7 / 2 = 3.5
 */
public class ArithmeticOperators {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. ARITHMETIC OPERATORS
        // ──────────────────────────────────────
        int a = 17, b = 5;

        System.out.println("=== Arithmetic Operators ===");
        System.out.println("a + b = " + (a + b));   // 22 (addition)
        System.out.println("a - b = " + (a - b));   // 12 (subtraction)
        System.out.println("a * b = " + (a * b));   // 85 (multiplication)
        System.out.println("a / b = " + (a / b));   // 3  (integer division!)
        System.out.println("a % b = " + (a % b));   // 2  (modulus/remainder)

        // ⚠️ Integer division truncates — cast to double for decimal result
        System.out.println("17 / 5 (int):    " + (17 / 5));           // 3
        System.out.println("17.0 / 5 (double): " + (17.0 / 5));      // 3.4
        System.out.println("(double)17 / 5:  " + ((double) 17 / 5)); // 3.4

        // ──────────────────────────────────────
        // 2. UNARY OPERATORS
        // ──────────────────────────────────────
        int x = 10;
        System.out.println("\n=== Unary Operators ===");
        System.out.println("+x = " + (+x));    // 10 (unary plus)
        System.out.println("-x = " + (-x));    // -10 (unary minus)

        // Increment / Decrement (same as C++)
        System.out.println("x   = " + x);       // 10
        System.out.println("x++ = " + x++);     // 10 (post-increment: use then add)
        System.out.println("x   = " + x);       // 11
        System.out.println("++x = " + (++x));   // 12 (pre-increment: add then use)
        System.out.println("x-- = " + x--);     // 12 (post-decrement)
        System.out.println("--x = " + (--x));   // 10 (pre-decrement)

        // ──────────────────────────────────────
        // 3. ASSIGNMENT OPERATORS
        // ──────────────────────────────────────
        int num = 100;
        System.out.println("\n=== Assignment Operators ===");

        num += 10;   // num = num + 10 → 110
        System.out.println("num += 10 → " + num);

        num -= 20;   // num = num - 20 → 90
        System.out.println("num -= 20 → " + num);

        num *= 2;    // num = num * 2 → 180
        System.out.println("num *= 2  → " + num);

        num /= 3;    // num = num / 3 → 60
        System.out.println("num /= 3  → " + num);

        num %= 7;    // num = num % 7 → 4
        System.out.println("num %%= 7  → " + num);

        // ──────────────────────────────────────
        // 4. MATH CLASS (like cmath in C++, Math in JS)
        // ──────────────────────────────────────
        System.out.println("\n=== Math Class ===");
        System.out.println("Math.abs(-5):     " + Math.abs(-5));       // 5
        System.out.println("Math.max(10, 20): " + Math.max(10, 20));   // 20
        System.out.println("Math.min(10, 20): " + Math.min(10, 20));   // 10
        System.out.println("Math.pow(2, 10):  " + Math.pow(2, 10));    // 1024.0
        System.out.println("Math.sqrt(144):   " + Math.sqrt(144));     // 12.0
        System.out.println("Math.round(3.7):  " + Math.round(3.7));    // 4
        System.out.println("Math.ceil(3.1):   " + Math.ceil(3.1));     // 4.0
        System.out.println("Math.floor(3.9):  " + Math.floor(3.9));    // 3.0
        System.out.println("Math.random():    " + Math.random());      // 0.0 to 0.999...

        // Random int between 1 and 100:
        int random = (int) (Math.random() * 100) + 1;
        System.out.println("Random (1-100):   " + random);
    }
}
