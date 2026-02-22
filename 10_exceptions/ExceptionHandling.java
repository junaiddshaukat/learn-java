package src.exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * ============================================
 *  LESSON 1: Exception Handling
 * ============================================
 * 
 * Java has CHECKED and UNCHECKED exceptions — unique to Java!
 * C++ has try/catch but no checked exceptions.
 * JS has try/catch with no type checking.
 * 
 * Exception Hierarchy:
 * Throwable
 * ├── Error (serious — don't catch these)
 * │   ├── OutOfMemoryError
 * │   └── StackOverflowError
 * └── Exception
 *     ├── IOException (CHECKED — must handle)
 *     ├── SQLException (CHECKED)
 *     └── RuntimeException (UNCHECKED)
 *         ├── NullPointerException
 *         ├── ArrayIndexOutOfBoundsException
 *         ├── ArithmeticException
 *         └── NumberFormatException
 */
public class ExceptionHandling {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. BASIC TRY-CATCH
        // ──────────────────────────────────────
        System.out.println("=== Basic Try-Catch ===");
        try {
            int result = 10 / 0;  // ArithmeticException!
            System.out.println("This won't execute: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());  // / by zero
        }
        System.out.println("Program continues after catch!");

        // ──────────────────────────────────────
        // 2. MULTIPLE CATCH BLOCKS
        // ──────────────────────────────────────
        System.out.println("\n=== Multiple Catches ===");
        try {
            int[] arr = {1, 2, 3};
            // arr[10] = 5;                    // ArrayIndexOutOfBoundsException
            String s = null;
            s.length();                        // NullPointerException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array error: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Null error: " + e.getMessage());
        } catch (Exception e) {
            // Catch-all (must be last — most general)
            System.out.println("General error: " + e.getMessage());
        }

        // Multi-catch (Java 7+) — same handler for multiple types
        System.out.println("\n=== Multi-Catch ===");
        try {
            int x = Integer.parseInt("abc"); // NumberFormatException
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Caught: " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 3. FINALLY BLOCK (always runs!)
        // ──────────────────────────────────────
        System.out.println("\n=== Finally Block ===");
        try {
            System.out.println("Inside try");
            int result = 10 / 2;
        } catch (Exception e) {
            System.out.println("Inside catch");
        } finally {
            System.out.println("Finally ALWAYS runs (cleanup code goes here)");
        }

        // ──────────────────────────────────────
        // 4. TRY-WITH-RESOURCES (Java 7+)
        //    Automatically closes resources (like RAII in C++)
        // ──────────────────────────────────────
        System.out.println("\n=== Try-With-Resources ===");
        // Old way:
        // Scanner sc = null;
        // try { sc = new Scanner(file); } finally { if (sc != null) sc.close(); }

        // New way (auto-closes):
        try {
            // This will throw FileNotFoundException since the file doesn't exist
            // But it demonstrates the syntax
            File file = new File("nonexistent.txt");
            try (Scanner sc = new Scanner(file)) {  // Auto-closed!
                while (sc.hasNextLine()) {
                    System.out.println(sc.nextLine());
                }
            } // sc.close() called automatically here
        } catch (FileNotFoundException e) {
            System.out.println("File not found (expected): " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 5. THROWING EXCEPTIONS
        // ──────────────────────────────────────
        System.out.println("\n=== Throwing Exceptions ===");
        try {
            validateAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            divide(10, 0);
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 6. CHECKED vs UNCHECKED
        // ──────────────────────────────────────
        System.out.println("\n=== Checked vs Unchecked ===");
        // Checked: compiler FORCES you to handle (IOException, etc.)
        // Unchecked: compiler doesn't force (RuntimeException subclasses)
        
        try {
            riskyFileOperation();
        } catch (FileNotFoundException e) {
            System.out.println("Handled checked exception: " + e.getMessage());
        }

        // ──────────────────────────────────────
        // 7. CUSTOM EXCEPTION
        // ──────────────────────────────────────
        System.out.println("\n=== Custom Exception ===");
        try {
            withdraw(100, 50);   // OK
            withdraw(100, 200);  // Exception!
        } catch (InsufficientFundsException e) {
            System.out.println("Caught custom: " + e.getMessage());
            System.out.println("  Deficit: $" + e.getDeficit());
        }

        /*
         * ══════════════════════════════════════
         * BEST PRACTICES:
         * ══════════════════════════════════════
         * 1. Catch specific exceptions, not just Exception
         * 2. Don't use exceptions for flow control
         * 3. Always close resources (use try-with-resources)
         * 4. Log exceptions properly (don't swallow them)
         * 5. Throw early, catch late
         * 6. Use custom exceptions for domain-specific errors
         */
    }

    // Method that throws unchecked exception
    static void validateAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative: " + age);
        }
    }

    static double divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return (double) a / b;
    }

    // Method that throws CHECKED exception (must declare with 'throws')
    static void riskyFileOperation() throws FileNotFoundException {
        throw new FileNotFoundException("config.txt not found");
    }

    // Method using custom exception
    static void withdraw(double balance, double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(amount - balance);
        }
        System.out.println("Withdrawal of $" + amount + " successful. Remaining: $" + (balance - amount));
    }
}

// ──────────────────────────────────────
// CUSTOM EXCEPTION CLASS
// ──────────────────────────────────────
class InsufficientFundsException extends Exception {
    private double deficit;

    public InsufficientFundsException(double deficit) {
        super("Insufficient funds. Deficit: $" + deficit);
        this.deficit = deficit;
    }

    public double getDeficit() {
        return deficit;
    }
}
