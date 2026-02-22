package src.controlflow;

/**
 * ============================================
 *  LESSON 2: Switch Statement
 * ============================================
 * 
 * Similar to C++ switch, but Java also supports:
 * - Strings in switch (since Java 7)
 * - Enhanced switch expressions (since Java 14)
 */
public class SwitchStatement {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. BASIC SWITCH (traditional — like C++)
        // ──────────────────────────────────────
        int day = 3;

        System.out.println("=== Basic Switch ===");
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;  // ⚠️ Don't forget break! (fall-through otherwise)
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Invalid day");
                break;
        }

        // ──────────────────────────────────────
        // 2. SWITCH WITH STRINGS (Java 7+, C++ can't do this!)
        // ──────────────────────────────────────
        String fruit = "Apple";

        System.out.println("\n=== Switch with Strings ===");
        switch (fruit) {
            case "Apple":
                System.out.println("🍎 It's an apple!");
                break;
            case "Banana":
                System.out.println("🍌 It's a banana!");
                break;
            case "Cherry":
                System.out.println("🍒 It's a cherry!");
                break;
            default:
                System.out.println("Unknown fruit");
        }

        // ──────────────────────────────────────
        // 3. FALL-THROUGH (intentional — grouping cases)
        // ──────────────────────────────────────
        int month = 3;

        System.out.println("\n=== Fall-Through (Grouping) ===");
        switch (month) {
            case 12: case 1: case 2:
                System.out.println("Winter");
                break;
            case 3: case 4: case 5:
                System.out.println("Spring");
                break;
            case 6: case 7: case 8:
                System.out.println("Summer");
                break;
            case 9: case 10: case 11:
                System.out.println("Autumn");
                break;
            default:
                System.out.println("Invalid month");
        }

        // ──────────────────────────────────────
        // 4. ENHANCED SWITCH EXPRESSION (Java 14+)
        //    No break needed! Arrow syntax like lambdas.
        // ──────────────────────────────────────
        System.out.println("\n=== Enhanced Switch (Java 14+) ===");

        String dayName = switch (day) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid";
        };
        System.out.println("Day " + day + " = " + dayName);

        // Multiple values per case:
        String type = switch (day) {
            case 1, 2, 3, 4, 5 -> "Weekday";
            case 6, 7           -> "Weekend";
            default             -> "Invalid";
        };
        System.out.println("Day " + day + " is a " + type);

        // Block body with yield (for complex logic):
        String message = switch (day) {
            case 1 -> "Start of the week!";
            case 5 -> "TGIF!";
            case 6, 7 -> {
                String emoji = "🎉";
                yield "Weekend " + emoji;  // 'yield' returns value from block
            }
            default -> "Regular day";
        };
        System.out.println(message);

        // ──────────────────────────────────────
        // 5. SWITCH WITH ENUMS (very common in Java)
        // ──────────────────────────────────────
        // See 09_oop/Enums.java for detailed enum examples

        // ──────────────────────────────────────
        // SUPPORTED TYPES IN SWITCH:
        // ──────────────────────────────────────
        /*
         * ✅ byte, short, int, char
         * ✅ String (Java 7+)
         * ✅ Enum types
         * ✅ Byte, Short, Integer, Character (wrappers)
         * ❌ long, float, double, boolean
         */
    }
}
