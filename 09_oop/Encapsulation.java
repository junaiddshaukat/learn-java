package src.oop;

/**
 * ============================================
 *  LESSON 2: Encapsulation (Getters/Setters)
 * ============================================
 * 
 * Encapsulation = hide internal data, expose through methods.
 * This is THE most important OOP concept in Java.
 * 
 * Access Modifiers:
 * ┌───────────────┬───────┬─────────┬──────────┬───────────┐
 * │ Modifier      │ Class │ Package │ Subclass │ Everywhere│
 * ├───────────────┼───────┼─────────┼──────────┼───────────┤
 * │ public        │  ✅   │   ✅    │    ✅    │    ✅     │
 * │ protected     │  ✅   │   ✅    │    ✅    │    ❌     │
 * │ (default)     │  ✅   │   ✅    │    ❌    │    ❌     │
 * │ private       │  ✅   │   ❌    │    ❌    │    ❌     │
 * └───────────────┴───────┴─────────┴──────────┴───────────┘
 * 
 * C++ also has public/protected/private.
 * Java adds "package-private" (no keyword = default).
 */
public class Encapsulation {

    // ──────────────────────────────────────
    // PRIVATE fields (hidden from outside)
    // ──────────────────────────────────────
    private String name;
    private int age;
    private double salary;

    // Constructor
    public Encapsulation(String name, int age, double salary) {
        this.name = name;
        setAge(age);        // Use setter for validation
        setSalary(salary);
    }

    // ──────────────────────────────────────
    // GETTERS (accessors) — read private fields
    // ──────────────────────────────────────
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    // ──────────────────────────────────────
    // SETTERS (mutators) — write with validation
    // ──────────────────────────────────────
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            System.out.println("Invalid name!");
        }
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("Invalid age: " + age);
            this.age = 0;
        }
    }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary can't be negative!");
            this.salary = 0;
        }
    }

    // Boolean getter convention: isXxx()
    public boolean isAdult() {
        return age >= 18;
    }

    @Override
    public String toString() {
        return String.format("Employee{name='%s', age=%d, salary=%.2f}", name, age, salary);
    }

    // ──────────────────────────────────────
    // MAIN
    // ──────────────────────────────────────
    public static void main(String[] args) {

        Encapsulation emp = new Encapsulation("Junaid", 25, 50000);

        System.out.println("=== Getters ===");
        System.out.println("Name: " + emp.getName());
        System.out.println("Age: " + emp.getAge());
        System.out.println("Salary: " + emp.getSalary());
        System.out.println("Is adult: " + emp.isAdult());

        System.out.println("\n=== Setters with Validation ===");
        emp.setAge(30);
        System.out.println("New age: " + emp.getAge());   // 30

        emp.setAge(-5);     // Invalid age: -5
        System.out.println("Age after invalid: " + emp.getAge()); // remains 30

        emp.setSalary(-100); // Salary can't be negative!
        emp.setName("");     // Invalid name!

        System.out.println("\n" + emp);

        // ❌ Cannot access private fields directly:
        // emp.name = "Hacker";      // Compile error!
        // emp.salary = 999999;      // Compile error!
    }
}
