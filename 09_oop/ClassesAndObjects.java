package src.oop;

/**
 * ============================================
 *  LESSON 1: Classes and Objects
 * ============================================
 * 
 * Java is PURE object-oriented (everything is in a class).
 * C++ has classes too, but Java enforces it more strictly.
 * JS has classes (ES6+) but they're syntactic sugar over prototypes.
 */
public class ClassesAndObjects {

    // ──────────────────────────────────────
    // DEFINING A CLASS
    // ──────────────────────────────────────
    
    // Instance variables (fields/properties)
    String name;
    int age;
    String email;

    // ──────────────────────────────────────
    // CONSTRUCTORS
    // ──────────────────────────────────────

    // Default constructor (no parameters)
    public ClassesAndObjects() {
        this.name = "Unknown";
        this.age = 0;
        this.email = "N/A";
    }

    // Parameterized constructor
    public ClassesAndObjects(String name, int age, String email) {
        this.name = name;     // 'this' refers to current object (like C++)
        this.age = age;
        this.email = email;
    }

    // Constructor overloading
    public ClassesAndObjects(String name, int age) {
        this(name, age, "N/A");  // Call another constructor with 'this()'
    }

    // ──────────────────────────────────────
    // INSTANCE METHODS
    // ──────────────────────────────────────
    
    public void introduce() {
        System.out.println("Hi, I'm " + name + ", age " + age);
    }

    public String getInfo() {
        return String.format("Name: %s, Age: %d, Email: %s", name, age, email);
    }

    // ──────────────────────────────────────
    // toString() — like JS toString() or C++ operator<<
    // ──────────────────────────────────────
    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }

    // ──────────────────────────────────────
    // MAIN METHOD
    // ──────────────────────────────────────
    public static void main(String[] args) {

        // Creating objects
        System.out.println("=== Creating Objects ===");
        ClassesAndObjects person1 = new ClassesAndObjects();
        ClassesAndObjects person2 = new ClassesAndObjects("Junaid", 25, "junaid@email.com");
        ClassesAndObjects person3 = new ClassesAndObjects("Ali", 30);

        // Accessing fields
        System.out.println("person1.name = " + person1.name);  // Unknown
        System.out.println("person2.name = " + person2.name);  // Junaid

        // Calling methods
        System.out.println("\n=== Calling Methods ===");
        person2.introduce();  // Hi, I'm Junaid, age 25
        System.out.println(person2.getInfo());

        // Modifying fields
        person1.name = "Bob";
        person1.age = 22;
        person1.introduce();

        // toString() is called automatically
        System.out.println("\n=== toString ===");
        System.out.println(person2);  // Calls toString() automatically

        // ──────────────────────────────────────
        // COMPARING OBJECTS
        // ──────────────────────────────────────
        System.out.println("\n=== Object Comparison ===");
        ClassesAndObjects a = new ClassesAndObjects("Test", 20);
        ClassesAndObjects b = new ClassesAndObjects("Test", 20);
        ClassesAndObjects c = a;

        System.out.println("a == b: " + (a == b));            // false (different objects)
        System.out.println("a == c: " + (a == c));            // true (same reference)
        System.out.println("a.equals(b): " + a.equals(b));    // false (default equals uses ==)
        // To fix this, override equals() — we'll cover that later

        /*
         * ══════════════════════════════════════
         * KEY CONCEPTS:
         * ══════════════════════════════════════
         * - 'new' keyword creates objects on the heap
         * - 'this' refers to current object
         * - this() calls another constructor (must be first line)
         * - @Override annotation marks overridden methods
         * - toString() is called when printing an object
         * - Java has NO destructor (uses garbage collection)
         *   C++ has: ~ClassName() { }
         *   Java: finalize() exists but is deprecated. Don't use it.
         */
    }
}
