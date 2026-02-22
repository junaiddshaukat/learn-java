package src.strings;

/**
 * ============================================
 *  LESSON 1: Strings in Java
 * ============================================
 * 
 * Strings in Java are OBJECTS, not char arrays (unlike C++).
 * They are IMMUTABLE (like JS strings).
 * 
 * String     → immutable (cannot change)
 * StringBuilder → mutable (can change, single-threaded)
 * StringBuffer  → mutable (thread-safe, slower)
 */
public class StringBasics {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. CREATING STRINGS
        // ──────────────────────────────────────
        String s1 = "Hello";               // String literal (uses String Pool)
        String s2 = "Hello";               // Same reference as s1 (pooled!)
        String s3 = new String("Hello");   // New object on heap (avoid this)

        System.out.println("=== String Creation ===");
        System.out.println("s1 == s2: " + (s1 == s2));         // true (same pool reference)
        System.out.println("s1 == s3: " + (s1 == s3));         // false (different objects)
        System.out.println("s1.equals(s3): " + s1.equals(s3)); // true (same content)

        // ──────────────────────────────────────
        // 2. COMMON STRING METHODS
        // ──────────────────────────────────────
        String text = "Hello, World!";

        System.out.println("\n=== String Methods ===");
        System.out.println("Length:       " + text.length());           // 13
        System.out.println("charAt(0):   " + text.charAt(0));          // H
        System.out.println("indexOf('o'): " + text.indexOf('o'));       // 4
        System.out.println("lastIndexOf: " + text.lastIndexOf('o'));    // 8
        System.out.println("substring(7): " + text.substring(7));       // World!
        System.out.println("substr(0,5):  " + text.substring(0, 5));    // Hello
        System.out.println("toUpper:     " + text.toUpperCase());       // HELLO, WORLD!
        System.out.println("toLower:     " + text.toLowerCase());       // hello, world!
        System.out.println("trim:        " + "  hi  ".trim());          // "hi"
        System.out.println("strip:       " + "  hi  ".strip());         // "hi" (Java 11+)
        System.out.println("replace:     " + text.replace("World", "Java")); // Hello, Java!
        System.out.println("contains:    " + text.contains("World"));   // true
        System.out.println("startsWith:  " + text.startsWith("Hello")); // true
        System.out.println("endsWith:    " + text.endsWith("!"));       // true
        System.out.println("isEmpty:     " + "".isEmpty());             // true
        System.out.println("isBlank:     " + "   ".isBlank());          // true (Java 11+)

        // ──────────────────────────────────────
        // 3. STRING COMPARISON
        // ──────────────────────────────────────
        System.out.println("\n=== Comparison ===");
        String a = "hello";
        String b = "HELLO";
        System.out.println("equals:           " + a.equals(b));           // false
        System.out.println("equalsIgnoreCase: " + a.equalsIgnoreCase(b)); // true
        System.out.println("compareTo:        " + a.compareTo(b));        // positive (h > H)

        // ──────────────────────────────────────
        // 4. STRING CONCATENATION
        // ──────────────────────────────────────
        System.out.println("\n=== Concatenation ===");
        String first = "Hello";
        String second = "World";

        // Method 1: + operator (creates new String each time)
        String result1 = first + " " + second;
        System.out.println(result1);

        // Method 2: concat()
        String result2 = first.concat(" ").concat(second);
        System.out.println(result2);

        // Method 3: String.format() (like sprintf in C++)
        String result3 = String.format("%s %s! You are %d years old.", first, second, 25);
        System.out.println(result3);

        // Method 4: String.join() (like JS Array.join())
        String result4 = String.join(", ", "Apple", "Banana", "Cherry");
        System.out.println(result4); // Apple, Banana, Cherry

        // ──────────────────────────────────────
        // 5. STRING SPLITTING & JOINING
        // ──────────────────────────────────────
        System.out.println("\n=== Split & Join ===");
        String csv = "Apple,Banana,Cherry,Date";
        String[] parts = csv.split(",");
        for (String part : parts) {
            System.out.println("  " + part);
        }

        String joined = String.join(" | ", parts);
        System.out.println("Joined: " + joined);

        // ──────────────────────────────────────
        // 6. STRING TO CHAR ARRAY & BACK
        // ──────────────────────────────────────
        System.out.println("\n=== Char Array ===");
        char[] chars = "Hello".toCharArray();
        for (char c : chars) {
            System.out.print(c + " ");
        }
        System.out.println();

        String fromChars = new String(chars);
        System.out.println("Back to string: " + fromChars);

        // ──────────────────────────────────────
        // 7. STRINGBUILDER (for efficient string building)
        // ──────────────────────────────────────
        System.out.println("\n=== StringBuilder ===");

        // ❌ BAD: String concatenation in loop (creates many objects)
        // String result = "";
        // for (int i = 0; i < 1000; i++) {
        //     result += i;  // Creates a new String EVERY iteration!
        // }

        // ✅ GOOD: Use StringBuilder
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(i);
            if (i < 9) sb.append(", ");
        }
        System.out.println(sb.toString()); // 0, 1, 2, 3, ...

        // StringBuilder methods:
        StringBuilder demo = new StringBuilder("Hello");
        demo.append(" World");           // Hello World
        demo.insert(5, ",");             // Hello, World
        demo.replace(7, 12, "Java");     // Hello, Java
        demo.delete(5, 6);               // Hello Java
        demo.reverse();                  // avaJ olleH
        System.out.println(demo);
        demo.reverse();                  // Hello Java
        System.out.println("Length: " + demo.length());
        System.out.println("Char at 0: " + demo.charAt(0));

        // ──────────────────────────────────────
        // 8. TEXT BLOCKS (Java 15+ — like JS template literals)
        // ──────────────────────────────────────
        System.out.println("\n=== Text Blocks (Java 15+) ===");
        String json = """
                {
                    "name": "Junaid",
                    "age": 25,
                    "language": "Java"
                }
                """;
        System.out.println(json);
    }
}
