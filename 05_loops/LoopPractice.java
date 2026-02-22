package src.loops;

/**
 * ============================================
 *  LESSON 2: Loop Practice Problems
 * ============================================
 * 
 * Try solving these yourself first, then check the solutions!
 */
public class LoopPractice {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // PROBLEM 1: Print numbers 1 to 10
        // ──────────────────────────────────────
        System.out.println("=== Problem 1: Numbers 1-10 ===");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // ──────────────────────────────────────
        // PROBLEM 2: Sum of 1 to N
        // ──────────────────────────────────────
        System.out.println("\n=== Problem 2: Sum of 1 to 100 ===");
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum += i;
        }
        System.out.println("Sum = " + sum); // 5050

        // ──────────────────────────────────────
        // PROBLEM 3: Factorial
        // ──────────────────────────────────────
        System.out.println("\n=== Problem 3: Factorial of 5 ===");
        int n = 5;
        long factorial = 1;
        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }
        System.out.println(n + "! = " + factorial); // 120

        // ──────────────────────────────────────
        // PROBLEM 4: Fibonacci Sequence
        // ──────────────────────────────────────
        System.out.println("\n=== Problem 4: First 10 Fibonacci Numbers ===");
        int a = 0, b = 1;
        for (int i = 0; i < 10; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();

        // ──────────────────────────────────────
        // PROBLEM 5: Reverse a Number
        // ──────────────────────────────────────
        System.out.println("\n=== Problem 5: Reverse 12345 ===");
        int number = 12345;
        int reversed = 0;
        int original = number;
        while (number > 0) {
            reversed = reversed * 10 + number % 10;
            number /= 10;
        }
        System.out.println(original + " reversed = " + reversed); // 54321

        // ──────────────────────────────────────
        // PROBLEM 6: Check if Prime
        // ──────────────────────────────────────
        System.out.println("\n=== Problem 6: Is 29 Prime? ===");
        int num = 29;
        boolean isPrime = num > 1;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(num + " is prime: " + isPrime); // true

        // ──────────────────────────────────────
        // PROBLEM 7: Star Pattern (Right Triangle)
        // ──────────────────────────────────────
        System.out.println("\n=== Problem 7: Star Pattern ===");
        int rows = 5;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
        /*
         * Output:
         * *
         * * *
         * * * *
         * * * * *
         * * * * * *
         */

        // ──────────────────────────────────────
        // PROBLEM 8: FizzBuzz (Classic Interview Question)
        // ──────────────────────────────────────
        System.out.println("\n=== Problem 8: FizzBuzz (1-20) ===");
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i + ": FizzBuzz");
            } else if (i % 3 == 0) {
                System.out.println(i + ": Fizz");
            } else if (i % 5 == 0) {
                System.out.println(i + ": Buzz");
            } else {
                System.out.println(i);
            }
        }
    }
}
