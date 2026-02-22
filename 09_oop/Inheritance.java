package src.oop;

/**
 * ============================================
 *  LESSON 3: Inheritance
 * ============================================
 * 
 * Java uses 'extends' for inheritance.
 * SINGLE inheritance only (unlike C++ which allows multiple).
 * For multiple inheritance behavior, use Interfaces.
 * 
 * C++:  class Dog : public Animal { }
 * Java: class Dog extends Animal { }
 */

// ──────────────────────────────────────
// PARENT (SUPER) CLASS
// ──────────────────────────────────────
class Animal {
    protected String name;
    protected int age;

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
        System.out.println("  Animal constructor called");
    }

    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void sleep() {
        System.out.println(name + " is sleeping.");
    }

    public String getInfo() {
        return name + " (age: " + age + ")";
    }

    @Override
    public String toString() {
        return "Animal{name='" + name + "', age=" + age + "}";
    }
}

// ──────────────────────────────────────
// CHILD (SUB) CLASS
// ──────────────────────────────────────
class Dog extends Animal {
    private String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);  // MUST call parent constructor first!
        this.breed = breed;
        System.out.println("  Dog constructor called");
    }

    // New method (not in parent)
    public void bark() {
        System.out.println(name + " says: Woof!");
    }

    // METHOD OVERRIDING (redefine parent's method)
    @Override     // ← This annotation is optional but recommended
    public void eat() {
        System.out.println(name + " is eating dog food.");
    }

    // Call parent's method using super
    public void parentEat() {
        super.eat();  // Calls Animal's eat()
    }

    @Override
    public String toString() {
        return "Dog{name='" + name + "', age=" + age + ", breed='" + breed + "'}";
    }
}

// Another child
class Cat extends Animal {
    private boolean isIndoor;

    public Cat(String name, int age, boolean isIndoor) {
        super(name, age);
        this.isIndoor = isIndoor;
    }

    public void meow() {
        System.out.println(name + " says: Meow!");
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating cat food.");
    }
}

// ──────────────────────────────────────
// MAIN CLASS
// ──────────────────────────────────────
public class Inheritance {
    public static void main(String[] args) {

        // Creating objects
        System.out.println("=== Constructor Chain ===");
        Dog dog = new Dog("Buddy", 3, "Labrador");
        // Output: Animal constructor called, then Dog constructor called

        System.out.println("\n=== Dog Methods ===");
        dog.eat();       // Overridden: "Buddy is eating dog food."
        dog.sleep();     // Inherited: "Buddy is sleeping."
        dog.bark();      // Own method: "Buddy says: Woof!"
        dog.parentEat(); // Super's method: "Buddy is eating."
        System.out.println(dog);

        System.out.println("\n=== Cat Methods ===");
        Cat cat = new Cat("Whiskers", 5, true);
        cat.eat();
        cat.meow();

        // ──────────────────────────────────────
        // POLYMORPHISM (parent reference, child object)
        // ──────────────────────────────────────
        System.out.println("\n=== Polymorphism ===");
        Animal myAnimal1 = new Dog("Rex", 2, "Shepherd");
        Animal myAnimal2 = new Cat("Luna", 4, false);

        myAnimal1.eat();  // Calls Dog's eat()  — runtime polymorphism!
        myAnimal2.eat();  // Calls Cat's eat()

        // myAnimal1.bark(); // ❌ ERROR: Animal reference can't see Dog methods
        // Must cast: ((Dog) myAnimal1).bark(); // ✅ Works

        // ──────────────────────────────────────
        // instanceof CHECK (before casting)
        // ──────────────────────────────────────
        System.out.println("\n=== instanceof ===");
        Animal[] animals = {
            new Dog("Buddy", 3, "Lab"),
            new Cat("Luna", 2, true),
            new Dog("Max", 5, "Poodle")
        };

        for (Animal a : animals) {
            a.eat();  // Polymorphic call
            
            if (a instanceof Dog d) {   // Pattern matching (Java 16+)
                d.bark();
            } else if (a instanceof Cat c) {
                c.meow();
            }
        }

        /*
         * ══════════════════════════════════════
         * KEY CONCEPTS:
         * ══════════════════════════════════════
         * - 'extends' for inheritance (single only)
         * - 'super' to call parent constructor/methods
         * - super() must be FIRST line in constructor
         * - @Override to override parent methods
         * - Polymorphism: parent ref can hold child object
         * - instanceof to check type before casting
         * - All classes implicitly extend Object class
         */
    }
}
