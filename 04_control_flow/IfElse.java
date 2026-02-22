package src.controlflow;

/**
 * ============================================
 *  LESSON 1: If-Else Statements
 * ============================================
 * 
 * Identical syntax to C++ and JS.
 * KEY DIFFERENCE: Conditions MUST be boolean.
 *   C++: if (1) { }          // ✅ works (truthy)
 *   JS:  if ("hello") { }    // ✅ works (truthy)
 *   Java: if (1) { }         // ❌ ERROR! Must be boolean
 */
public class IfElse {
    public static void main(String[] args) {

        int age = 20;
        int score = 85;

        // ──────────────────────────────────────
        // 1. SIMPLE IF
        // ──────────────────────────────────────
        System.out.println("=== Simple If ===");
        if (age >= 18) {
            System.out.println("You are an adult.");
        }

        // ──────────────────────────────────────
        // 2. IF-ELSE
        // ──────────────────────────────────────
        System.out.println("\n=== If-Else ===");
        if (age >= 18) {
            System.out.println("You can vote.");
        } else {
            System.out.println("You cannot vote yet.");
        }

        // ──────────────────────────────────────
        // 3. IF-ELSE IF-ELSE (ladder)
        // ──────────────────────────────────────
        System.out.println("\n=== Grade Calculator ===");
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }

        // ──────────────────────────────────────
        // 4. NESTED IF
        // ──────────────────────────────────────
        System.out.println("\n=== Nested If ===");
        boolean hasLicense = true;

        if (age >= 18) {
            if (hasLicense) {
                System.out.println("You can drive!");
            } else {
                System.out.println("Get a license first.");
            }
        } else {
            System.out.println("Too young to drive.");
        }

        // ──────────────────────────────────────
        // 5. LOGICAL OPERATORS IN CONDITIONS
        // ──────────────────────────────────────
        System.out.println("\n=== Combined Conditions ===");
        int temperature = 25;
        boolean isRaining = false;

        // AND: both must be true
        if (temperature > 20 && !isRaining) {
            System.out.println("Perfect weather for a walk!");
        }

        // OR: at least one must be true
        if (temperature > 30 || isRaining) {
            System.out.println("Stay inside.");
        } else {
            System.out.println("Go outside!");
        }

        // ──────────────────────────────────────
        // 6. TERNARY OPERATOR (shorthand if-else)
        // ──────────────────────────────────────
        System.out.println("\n=== Ternary ===");
        String status = (age >= 18) ? "Adult" : "Minor";
        System.out.println("Status: " + status);

        // Nested ternary (use sparingly — hard to read)
        String category = (age < 13) ? "Child" :
                          (age < 18) ? "Teen" :
                          (age < 65) ? "Adult" : "Senior";
        System.out.println("Category: " + category);

        // ──────────────────────────────────────
        // 7. COMMON MISTAKES TO AVOID
        // ──────────────────────────────────────
        System.out.println("\n=== Common Mistakes ===");

        // ❌ Mistake 1: Using = instead of == 
        // if (age = 18) { }  // ❌ Assignment, not comparison!
        //                     // Java catches this (unlike C++)

        // ❌ Mistake 2: Comparing strings with ==
        String name = new String("Junaid");
        // if (name == "Junaid") { }  // ❌ Compares references, not values!
        if (name.equals("Junaid")) {  // ✅ Correct way
            System.out.println("Strings match using .equals()");
        }

        // ❌ Mistake 3: Empty if body
        // if (age > 18);  // The semicolon makes it do nothing!
        //     System.out.println("This ALWAYS runs!");

        // ✅ Tip: Always use braces, even for single statements
        if (age > 18) {
            System.out.println("Using braces is a good habit.");
        }
    }
}
