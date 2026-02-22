package src.arrays;

import java.util.Arrays;

/**
 * ============================================
 *  LESSON 1: Arrays
 * ============================================
 * 
 * Arrays in Java are OBJECTS (unlike C++ raw arrays).
 * Fixed-size once created (use ArrayList for dynamic size).
 * 
 * C++ equiv:  int arr[5] = {1,2,3,4,5};
 * JS equiv:   let arr = [1,2,3,4,5]; (but JS arrays are dynamic)
 */
public class ArrayBasics {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. DECLARING & INITIALIZING ARRAYS
        // ──────────────────────────────────────
        int[] numbers = {10, 20, 30, 40, 50};     // Literal (preferred)
        int[] empty = new int[5];                   // Default values (all 0)
        String[] names = {"Alice", "Bob", "Charlie"};

        // Alternative syntax (C-style, but Java prefers type[] name)
        int anotherWay[] = {1, 2, 3};  // Works but not recommended

        // ──────────────────────────────────────
        // 2. ACCESSING ELEMENTS
        // ──────────────────────────────────────
        System.out.println("=== Access Elements ===");
        System.out.println("First:  " + numbers[0]);          // 10
        System.out.println("Last:   " + numbers[numbers.length - 1]); // 50
        System.out.println("Length: " + numbers.length);       // 5 (not .length()!)

        // ⚠️ .length (no parentheses) — it's a field, not a method
        // String uses .length() with parentheses
        // ArrayList uses .size()

        // ──────────────────────────────────────
        // 3. MODIFYING ELEMENTS
        // ──────────────────────────────────────
        numbers[0] = 100;
        System.out.println("\nAfter modification: " + Arrays.toString(numbers));

        // ──────────────────────────────────────
        // 4. ITERATING ARRAYS
        // ──────────────────────────────────────
        System.out.println("\n=== Iterating ===");

        // Method 1: Classic for loop (when you need index)
        System.out.print("For loop:     ");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // Method 2: Enhanced for-each (when you just need values)
        System.out.print("For-each:     ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // ──────────────────────────────────────
        // 5. ARRAYS UTILITY CLASS
        // ──────────────────────────────────────
        int[] arr = {5, 3, 8, 1, 9, 2};

        System.out.println("\n=== Arrays Utility ===");
        System.out.println("Original: " + Arrays.toString(arr));

        Arrays.sort(arr);
        System.out.println("Sorted:   " + Arrays.toString(arr));

        int index = Arrays.binarySearch(arr, 8);   // Array must be sorted!
        System.out.println("Index of 8: " + index);

        int[] copy = Arrays.copyOf(arr, arr.length);
        System.out.println("Copy: " + Arrays.toString(copy));

        int[] filled = new int[5];
        Arrays.fill(filled, 42);
        System.out.println("Filled: " + Arrays.toString(filled));

        boolean areEqual = Arrays.equals(arr, copy);
        System.out.println("arr equals copy: " + areEqual);

        // ──────────────────────────────────────
        // 6. MULTI-DIMENSIONAL ARRAYS
        // ──────────────────────────────────────
        System.out.println("\n=== 2D Array (Matrix) ===");

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Access: matrix[row][col]
        System.out.println("matrix[1][2] = " + matrix[1][2]); // 6

        // Iterate 2D array
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        // For-each on 2D:
        System.out.println("\nFor-each on 2D:");
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%4d", val);
            }
            System.out.println();
        }

        // Jagged array (rows with different lengths)
        int[][] jagged = {
            {1, 2},
            {3, 4, 5},
            {6}
        };
        System.out.println("\nJagged array:");
        for (int[] row : jagged) {
            System.out.println(Arrays.toString(row));
        }

        // ──────────────────────────────────────
        // 7. COMMON ARRAY OPERATIONS
        // ──────────────────────────────────────
        System.out.println("\n=== Common Operations ===");

        int[] data = {45, 12, 78, 33, 91, 56};

        // Find max
        int max = data[0];
        for (int val : data) {
            if (val > max) max = val;
        }
        System.out.println("Max: " + max);

        // Find min
        int min = data[0];
        for (int val : data) {
            if (val < min) min = val;
        }
        System.out.println("Min: " + min);

        // Sum
        int sum = 0;
        for (int val : data) {
            sum += val;
        }
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / data.length);
    }
}
