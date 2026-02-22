package src.oop;

/**
 * ============================================
 *  LESSON 5: Static, Final & Enums
 * ============================================
 * 
 * static = belongs to class, not instance
 * final = cannot be changed/overridden/extended
 * enum = fixed set of constants (much more powerful than C++ enums)
 */
public class StaticFinalEnums {

    // ──────────────────────────────────────
    // 1. STATIC MEMBERS
    // ──────────────────────────────────────
    private String name;          // Instance variable (per object)
    private static int count = 0; // Static variable (shared by ALL objects)

    public StaticFinalEnums(String name) {
        this.name = name;
        count++;  // Incremented for every new object
    }

    // Instance method — needs an object to call
    public String getName() {
        return name;
    }

    // Static method — called on the class, not object
    public static int getCount() {
        // return name; // ❌ Can't access instance variables from static method
        return count;
    }

    // Static block — runs ONCE when class is loaded
    static {
        System.out.println("Static block executed! (runs before main)");
    }

    // ──────────────────────────────────────
    // 2. FINAL KEYWORD
    // ──────────────────────────────────────

    // Final variable = constant
    static final double PI = 3.14159;
    static final String APP_NAME = "LearnJava";

    // Final method = cannot be overridden by subclasses
    // public final void importantMethod() { }

    // Final class = cannot be extended (String class is final!)
    // public final class CannotExtend { }

    // ──────────────────────────────────────
    // 3. ENUMS
    // ──────────────────────────────────────
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    // Advanced enum with fields and methods!
    enum Planet {
        MERCURY(3.303e+23, 2.4397e6),
        VENUS  (4.869e+24, 6.0518e6),
        EARTH  (5.976e+24, 6.37814e6),
        MARS   (6.421e+23, 3.3972e6);

        private final double mass;    // in kg
        private final double radius;  // in meters

        // Enum constructor (always private)
        Planet(double mass, double radius) {
            this.mass = mass;
            this.radius = radius;
        }

        // Enum method
        double surfaceGravity() {
            final double G = 6.67300E-11;
            return G * mass / (radius * radius);
        }

        double surfaceWeight(double otherMass) {
            return otherMass * surfaceGravity();
        }
    }

    // ──────────────────────────────────────
    // MAIN
    // ──────────────────────────────────────
    public static void main(String[] args) {

        // --- Static ---
        System.out.println("=== Static Members ===");
        System.out.println("Count before: " + StaticFinalEnums.getCount()); // 0

        StaticFinalEnums obj1 = new StaticFinalEnums("Alice");
        StaticFinalEnums obj2 = new StaticFinalEnums("Bob");
        StaticFinalEnums obj3 = new StaticFinalEnums("Charlie");

        System.out.println("Count after 3 objects: " + StaticFinalEnums.getCount()); // 3

        // Instance vs Static access
        System.out.println("obj1.getName(): " + obj1.getName());    // Alice (instance)
        // System.out.println(obj1.getCount()); // ⚠️ Works but bad practice
        System.out.println("Class.getCount(): " + StaticFinalEnums.getCount()); // ✅ Correct

        // --- Final ---
        System.out.println("\n=== Final (Constants) ===");
        System.out.println("PI = " + PI);
        System.out.println("APP = " + APP_NAME);
        // PI = 3.14; // ❌ Cannot reassign final variable

        // --- Enums ---
        System.out.println("\n=== Basic Enum ===");
        Day today = Day.WEDNESDAY;
        System.out.println("Today is: " + today);

        // Switch with enum
        switch (today) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY ->
                System.out.println("It's a weekday");
            case SATURDAY, SUNDAY ->
                System.out.println("It's the weekend!");
        }

        // Enum methods
        System.out.println("Name: " + today.name());         // WEDNESDAY
        System.out.println("Ordinal: " + today.ordinal());   // 2 (0-indexed)

        // Iterate all values
        System.out.println("\nAll days:");
        for (Day d : Day.values()) {
            System.out.println("  " + d.ordinal() + ": " + d);
        }

        // String to Enum
        Day parsed = Day.valueOf("FRIDAY");
        System.out.println("Parsed: " + parsed);

        // --- Advanced Enum ---
        System.out.println("\n=== Advanced Enum (Planet) ===");
        double earthWeight = 75.0; // kg
        double mass = earthWeight / Planet.EARTH.surfaceGravity();

        for (Planet p : Planet.values()) {
            System.out.printf("  Your weight on %s: %.2f N%n", p, p.surfaceWeight(mass));
        }
    }
}
