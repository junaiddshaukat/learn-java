package src.loops;

/**
 * ============================================
 *  LESSON 1: For, While, Do-While Loops
 * ============================================
 * 
 * Loop syntax is IDENTICAL to C++.
 * Java adds: enhanced for-each loop (like JS for...of)
 */
public class Loops {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. FOR LOOP (same as C++)
        // ──────────────────────────────────────
        System.out.println("=== For Loop ===");
        for (int i = 0; i < 5; i++) {
            System.out.println("i = " + i);
        }

        // Multiple variables:
        System.out.println("\n--- Multiple Variables ---");
        for (int i = 0, j = 10; i < j; i++, j--) {
            System.out.println("i=" + i + ", j=" + j);
        }

        // ──────────────────────────────────────
        // 2. WHILE LOOP
        // ──────────────────────────────────────
        System.out.println("\n=== While Loop ===");
        int count = 0;
        while (count < 5) {
            System.out.println("count = " + count);
            count++;
        }

        // ──────────────────────────────────────
        // 3. DO-WHILE LOOP (runs at least once)
        // ──────────────────────────────────────
        System.out.println("\n=== Do-While Loop ===");
        int num = 10;
        do {
            System.out.println("num = " + num);
            num--;
        } while (num > 7);

        // Even runs once when condition is false:
        int x = 100;
        do {
            System.out.println("This runs once even though x > 5: x = " + x);
        } while (x < 5);

        // ──────────────────────────────────────
        // 4. ENHANCED FOR-EACH LOOP
        //    Like:  for...of in JS
        //    Like:  range-based for in C++
        // ──────────────────────────────────────
        System.out.println("\n=== For-Each Loop ===");
        int[] numbers = {10, 20, 30, 40, 50};

        for (int n : numbers) {
            System.out.println("Value: " + n);
        }

        // Works with any Iterable (arrays, lists, sets, etc.)
        String[] fruits = {"Apple", "Banana", "Cherry"};
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }

        // ⚠️ For-each limitations:
        // - Cannot modify array elements
        // - No access to index
        // - Cannot iterate in reverse

        // ──────────────────────────────────────
        // 5. BREAK & CONTINUE
        // ──────────────────────────────────────
        System.out.println("\n=== Break ===");
        for (int i = 0; i < 10; i++) {
            if (i == 5) break;   // Exit loop entirely
            System.out.println("i = " + i);
        }
        // Output: 0, 1, 2, 3, 4

        System.out.println("\n=== Continue ===");
        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) continue;   // Skip even numbers
            System.out.println("i = " + i);
        }
        // Output: 1, 3, 5, 7, 9

        // ──────────────────────────────────────
        // 6. LABELED BREAK/CONTINUE (Java-specific!)
        //    Useful for breaking out of nested loops
        // ──────────────────────────────────────
        System.out.println("\n=== Labeled Break ===");
        outer:  // This is a label
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (i == 1 && j == 1) {
                    System.out.println("Breaking at i=" + i + ", j=" + j);
                    break outer;  // Breaks out of BOTH loops!
                }
                System.out.println("i=" + i + ", j=" + j);
            }
        }
        // In C++, you'd need a flag variable or goto for this

        // ──────────────────────────────────────
        // 7. NESTED LOOPS
        // ──────────────────────────────────────
        System.out.println("\n=== Nested Loops (Multiplication Table) ===");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }

        // ──────────────────────────────────────
        // 8. INFINITE LOOPS (be careful!)
        // ──────────────────────────────────────
        // for (;;) { }           // Infinite for loop
        // while (true) { }      // Infinite while loop
        // do { } while (true);  // Infinite do-while loop

        // Common pattern: infinite loop with break condition
        // while (true) {
        //     String input = scanner.nextLine();
        //     if (input.equals("quit")) break;
        // }
    }
}
