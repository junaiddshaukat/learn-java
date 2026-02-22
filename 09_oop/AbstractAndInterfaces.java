package src.oop;

/**
 * ============================================
 *  LESSON 4: Abstract Classes & Interfaces
 * ============================================
 * 
 * Abstract class = partially implemented class (can't be instantiated)
 * Interface = contract of methods a class must implement
 * 
 * C++ equivalent: pure virtual functions (= 0)
 * JS equivalent:  no direct equivalent (TypeScript has interfaces)
 */

// ──────────────────────────────────────
// ABSTRACT CLASS
// ──────────────────────────────────────
abstract class Shape {
    String color;

    // Abstract constructor
    public Shape(String color) {
        this.color = color;
    }

    // Abstract methods (no body — subclasses MUST implement)
    abstract double area();
    abstract double perimeter();

    // Concrete methods (has body — subclasses inherit this)
    public void display() {
        System.out.printf("  %s shape: area=%.2f, perimeter=%.2f%n",
            color, area(), perimeter());
    }
}

class Circle extends Shape {
    double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    double width, height;

    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    double area() {
        return width * height;
    }

    @Override
    double perimeter() {
        return 2 * (width + height);
    }
}

// ──────────────────────────────────────
// INTERFACES
// ──────────────────────────────────────

// Interface = pure contract (like pure virtual class in C++)
interface Drawable {
    void draw();      // implicitly public abstract

    // Default method (Java 8+) — has implementation!
    default void erase() {
        System.out.println("  Erasing drawing...");
    }

    // Static method in interface (Java 8+)
    static void info() {
        System.out.println("  Drawable interface v1.0");
    }
}

interface Resizable {
    void resize(double factor);
}

// A class can implement MULTIPLE interfaces (Java's answer to multiple inheritance!)
interface Printable {
    void print();
}

// ──────────────────────────────────────
// CLASS IMPLEMENTING MULTIPLE INTERFACES
// ──────────────────────────────────────
class Square extends Shape implements Drawable, Resizable, Printable {
    double side;

    public Square(String color, double side) {
        super(color);
        this.side = side;
    }

    @Override
    double area() { return side * side; }

    @Override
    double perimeter() { return 4 * side; }

    @Override
    public void draw() { System.out.println("  Drawing a " + color + " square"); }

    @Override
    public void resize(double factor) {
        side *= factor;
        System.out.println("  Resized to side=" + side);
    }

    @Override
    public void print() { System.out.println("  Printing square info: side=" + side); }
}

// ──────────────────────────────────────
// MAIN CLASS
// ──────────────────────────────────────
public class AbstractAndInterfaces {
    public static void main(String[] args) {

        // ❌ Cannot instantiate abstract class:
        // Shape s = new Shape("red"); // Compile error!

        // ✅ Can create instances of concrete subclasses
        System.out.println("=== Abstract Class ===");
        Shape circle = new Circle("Red", 5);
        Shape rect = new Rectangle("Blue", 4, 6);
        circle.display();
        rect.display();

        // Array of abstract type (polymorphism)
        Shape[] shapes = { circle, rect, new Circle("Green", 3) };
        double totalArea = 0;
        for (Shape s : shapes) {
            totalArea += s.area();
        }
        System.out.println("Total area: " + String.format("%.2f", totalArea));

        // ──────────────────────────────────────
        System.out.println("\n=== Interfaces ===");
        Square sq = new Square("Yellow", 5);
        sq.display();    // From Shape (abstract class)
        sq.draw();       // From Drawable interface
        sq.resize(2);    // From Resizable interface
        sq.print();      // From Printable interface
        sq.erase();      // Default method from Drawable
        Drawable.info();  // Static interface method

        // Interface as type (polymorphism)
        Drawable drawable = sq;
        drawable.draw();

        Resizable resizable = sq;
        resizable.resize(0.5);

        /*
         * ══════════════════════════════════════
         * ABSTRACT CLASS vs INTERFACE:
         * ══════════════════════════════════════
         * 
         * Abstract Class:
         * - Can have constructors
         * - Can have instance variables
         * - Can have concrete methods
         * - Single inheritance only
         * - Use when: classes share common state/behavior
         * 
         * Interface:
         * - Cannot have constructors
         * - Only constants (public static final)
         * - All methods are public by default
         * - Can have default & static methods (Java 8+)
         * - Multiple interfaces per class ✅
         * - Use when: unrelated classes need same capability
         * 
         * RULE OF THUMB:
         * "Is-a" relationship → Abstract class (Dog IS-A Animal)
         * "Can-do" relationship → Interface (Dog CAN Swim, CAN Fetch)
         */
    }
}
