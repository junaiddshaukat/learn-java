package src.basics;

/**
 * ============================================
 *  LESSON 1: Hello World - Your First Java Program
 * ============================================
 * 
 * KEY CONCEPTS:
 * - Every Java program needs a class
 * - The filename MUST match the public class name
 * - main() is the entry point (like int main() in C++)
 * - System.out.println() prints to console (like cout or console.log)
 * 
 * HOW TO RUN:
 *   cd src/01_basics
 *   javac HelloWorld.java
 *   java HelloWorld
 * 
 * C++ equivalent:    int main() { cout << "Hello"; return 0; }
 * JS equivalent:     console.log("Hello");
 */
public class HelloWorld {
    public static void main(String[] args) {

        // 1. Print with newline
        System.out.println("Hello, World!");

        // 2. Print WITHOUT newline (like cout without endl)
        System.out.print("Hello ");
        System.out.print("Java!\n");

        // 3. Formatted print (like printf in C++)
        String name = "Junaid";
        int age = 25;
        System.out.printf("Name: %s, Age: %d%n", name, age);

        // 4. String concatenation in print
        System.out.println("My name is " + name + " and I am " + age + " years old.");
    }
}
