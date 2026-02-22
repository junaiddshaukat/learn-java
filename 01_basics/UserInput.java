package src.basics;

import java.util.Scanner;  // Must import Scanner class

/**
 * ============================================
 *  LESSON 4: Taking User Input
 * ============================================
 * 
 * C++ uses:  cin >> variable;
 * JS uses:   prompt() or readline
 * Java uses: Scanner class
 */
public class UserInput {
    public static void main(String[] args) {
        
        // Create a Scanner object to read input
        Scanner scanner = new Scanner(System.in);

        // ──────────────────────────────────────
        // 1. READ A STRING
        // ──────────────────────────────────────
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();  // Reads entire line

        // ──────────────────────────────────────
        // 2. READ AN INTEGER
        // ──────────────────────────────────────
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();       // Reads an int

        // ──────────────────────────────────────
        // 3. READ A DOUBLE
        // ──────────────────────────────────────
        System.out.print("Enter your GPA: ");
        double gpa = scanner.nextDouble(); // Reads a double

        // ──────────────────────────────────────
        // 4. READ A SINGLE WORD
        // ──────────────────────────────────────
        scanner.nextLine(); // ⚠️ Consume leftover newline (common gotcha!)
        System.out.print("Enter your city: ");
        String city = scanner.next();      // Reads one word only

        // ──────────────────────────────────────
        // OUTPUT
        // ──────────────────────────────────────
        System.out.println("\n--- Your Info ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("GPA: " + gpa);
        System.out.println("City: " + city);

        // ⚠️ IMPORTANT: Always close the scanner when done
        scanner.close();

        /*
         * COMMON SCANNER METHODS:
         * ┌──────────────────┬────────────────────────┐
         * │ Method           │ Reads                  │
         * ├──────────────────┼────────────────────────┤
         * │ nextLine()       │ Entire line (String)   │
         * │ next()           │ Single word (String)   │
         * │ nextInt()        │ int                    │
         * │ nextDouble()     │ double                 │
         * │ nextFloat()      │ float                  │
         * │ nextLong()       │ long                   │
         * │ nextBoolean()    │ boolean                │
         * │ hasNext()        │ Check if input exists  │
         * └──────────────────┴────────────────────────┘
         * 
         * ⚠️ GOTCHA: After nextInt()/nextDouble(), call nextLine() 
         * to consume the leftover newline character before reading 
         * the next string. This is the #1 Scanner bug for beginners!
         */
    }
}
