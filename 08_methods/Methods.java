package src.methods;

/**
 * ============================================
 *  LESSON 1: Methods (Functions)
 * ============================================
 * 
 * In Java, ALL functions MUST be inside a class.
 * No free/standalone functions like C++ or JS.
 * 
 * Syntax:
 *   accessModifier returnType methodName(parameters) {
 *       // body
 *   }
 * 
 * C++: int add(int a, int b) { return a + b; }
 * JS:  function add(a, b) { return a + b; }
 * Java: public static int add(int a, int b) { return a + b; }
 */
public class Methods {
    
    // ──────────────────────────────────────
    // 1. BASIC METHOD (no return, no params)
    // ──────────────────────────────────────
    static void sayHello() {
        System.out.println("Hello from a method!");
    }

    // ──────────────────────────────────────
    // 2. METHOD WITH PARAMETERS
    // ──────────────────────────────────────
    static void greet(String name) {
        System.out.println("Hello, " + name + "!");
    }

    // ──────────────────────────────────────
    // 3. METHOD WITH RETURN VALUE
    // ──────────────────────────────────────
    static int add(int a, int b) {
        return a + b;
    }

    static double average(double[] numbers) {
        double sum = 0;
        for (double n : numbers) {
            sum += n;
        }
        return sum / numbers.length;
    }

    // ──────────────────────────────────────
    // 4. METHOD OVERLOADING (same name, different parameters)
    //    Similar to C++, but JS doesn't have this
    // ──────────────────────────────────────
    static int multiply(int a, int b) {
        return a * b;
    }

    static double multiply(double a, double b) {
        return a * b;
    }

    static int multiply(int a, int b, int c) {
        return a * b * c;
    }

    // ──────────────────────────────────────
    // 5. VARIABLE ARGUMENTS (like ...args in JS)
    // ──────────────────────────────────────
    static int sum(int... numbers) {  // varargs — treated as an array
        int total = 0;
        for (int n : numbers) {
            total += n;
        }
        return total;
    }

    // ──────────────────────────────────────
    // 6. PASS BY VALUE (Java is ALWAYS pass-by-value!)
    // ──────────────────────────────────────
    // Primitives: copy of value is passed (can't modify original)
    static void tryToChange(int x) {
        x = 100;  // Only changes local copy
    }

    // Arrays/Objects: copy of REFERENCE is passed (can modify contents!)
    static void modifyArray(int[] arr) {
        arr[0] = 999;  // Modifies original array!
    }

    // ──────────────────────────────────────
    // 7. RECURSION
    // ──────────────────────────────────────
    static long factorial(int n) {
        if (n <= 1) return 1;          // Base case
        return n * factorial(n - 1);   // Recursive case
    }

    static int fibonacci(int n) {
        if (n <= 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // ──────────────────────────────────────
    // MAIN METHOD
    // ──────────────────────────────────────
    public static void main(String[] args) {

        // Call basic method
        System.out.println("=== Basic Methods ===");
        sayHello();
        greet("Junaid");

        // Call method with return
        System.out.println("\n=== Return Values ===");
        int result = add(10, 20);
        System.out.println("10 + 20 = " + result);

        double avg = average(new double[]{90, 85, 92, 78});
        System.out.println("Average: " + avg);

        // Overloaded methods
        System.out.println("\n=== Overloading ===");
        System.out.println("multiply(3, 4):      " + multiply(3, 4));       // 12
        System.out.println("multiply(3.5, 4.5):  " + multiply(3.5, 4.5));   // 15.75
        System.out.println("multiply(2, 3, 4):   " + multiply(2, 3, 4));    // 24

        // Varargs
        System.out.println("\n=== Varargs ===");
        System.out.println("sum(1, 2):       " + sum(1, 2));          // 3
        System.out.println("sum(1, 2, 3, 4): " + sum(1, 2, 3, 4));    // 10
        System.out.println("sum():           " + sum());               // 0

        // Pass by value
        System.out.println("\n=== Pass by Value ===");
        int num = 42;
        tryToChange(num);
        System.out.println("After tryToChange: " + num); // Still 42!

        int[] myArr = {1, 2, 3};
        modifyArray(myArr);
        System.out.println("After modifyArray: " + myArr[0]); // 999! (reference was passed)

        // Recursion
        System.out.println("\n=== Recursion ===");
        System.out.println("5! = " + factorial(5));          // 120
        System.out.println("fib(10) = " + fibonacci(10));    // 55

        /*
         * ══════════════════════════════════════
         * KEY TAKEAWAYS:
         * ══════════════════════════════════════
         * 1. All methods must be inside a class
         * 2. 'static' methods belong to the class, not an instance
         *    (We'll learn about instance methods in OOP)
         * 3. Java is ALWAYS pass-by-value
         *    - Primitives: copy of VALUE
         *    - Objects/Arrays: copy of REFERENCE
         * 4. Method overloading = same name, different parameter types/count
         * 5. varargs (int...) allows flexible number of arguments
         */
    }
}
