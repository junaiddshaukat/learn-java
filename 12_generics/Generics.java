package src.generics;

import java.util.ArrayList;
import java.util.List;

/**
 * ============================================
 *  LESSON 1: Generics
 * ============================================
 * 
 * Generics = type parameters (like C++ templates but with TYPE ERASURE).
 * JS doesn't have generics (TypeScript does).
 * 
 * C++:  template<typename T> class Box { T item; };
 * Java: class Box<T> { T item; }
 * 
 * KEY DIFFERENCE from C++ templates:
 * - Java generics use TYPE ERASURE (types removed at runtime)
 * - C++ templates generate separate code for each type
 * - Java generics only work with objects (not primitives)
 *   Box<int> ❌  →  Box<Integer> ✅
 */
public class Generics {

    // ──────────────────────────────────────
    // 1. GENERIC CLASS
    // ──────────────────────────────────────
    static class Box<T> {
        private T item;

        public Box(T item) {
            this.item = item;
        }

        public T getItem() {
            return item;
        }

        public void setItem(T item) {
            this.item = item;
        }

        @Override
        public String toString() {
            return "Box{" + item + "}";
        }
    }

    // Multiple type parameters
    static class Pair<K, V> {
        private K key;
        private V value;

        public Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        public K getKey() { return key; }
        public V getValue() { return value; }

        @Override
        public String toString() {
            return key + " = " + value;
        }
    }

    // ──────────────────────────────────────
    // 2. GENERIC METHODS
    // ──────────────────────────────────────
    static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    static <T extends Comparable<T>> T findMax(T[] array) {
        T max = array[0];
        for (T item : array) {
            if (item.compareTo(max) > 0) {
                max = item;
            }
        }
        return max;
    }

    // ──────────────────────────────────────
    // 3. BOUNDED TYPE PARAMETERS
    // ──────────────────────────────────────
    // T must be a Number or subclass of Number
    static <T extends Number> double sum(List<T> list) {
        double total = 0;
        for (T item : list) {
            total += item.doubleValue();
        }
        return total;
    }

    // Multiple bounds: T must implement both Comparable AND Serializable
    // static <T extends Comparable<T> & java.io.Serializable> void doSomething(T item) { }

    // ──────────────────────────────────────
    // 4. WILDCARDS
    // ──────────────────────────────────────

    // Unbounded wildcard: accepts any type
    static void printList(List<?> list) {
        for (Object item : list) {
            System.out.print(item + " ");
        }
        System.out.println();
    }

    // Upper bounded: accepts Number and subclasses
    static double sumWildcard(List<? extends Number> list) {
        double total = 0;
        for (Number n : list) {
            total += n.doubleValue();
        }
        return total;
    }

    // Lower bounded: accepts Integer and superclasses
    static void addIntegers(List<? super Integer> list) {
        list.add(1);
        list.add(2);
        list.add(3);
    }

    // ──────────────────────────────────────
    // MAIN
    // ──────────────────────────────────────
    public static void main(String[] args) {

        // Generic class
        System.out.println("=== Generic Class ===");
        Box<String> stringBox = new Box<>("Hello");
        Box<Integer> intBox = new Box<>(42);
        Box<Double> doubleBox = new Box<>(3.14);

        System.out.println("String box: " + stringBox);
        System.out.println("Int box: " + intBox);
        System.out.println("Double box: " + doubleBox.getItem());

        Pair<String, Integer> pair = new Pair<>("Age", 25);
        System.out.println("Pair: " + pair);

        // Generic method
        System.out.println("\n=== Generic Method ===");
        Integer[] intArr = {1, 2, 3, 4, 5};
        String[] strArr = {"Hello", "World", "Java"};
        System.out.print("Int array: "); printArray(intArr);
        System.out.print("Str array: "); printArray(strArr);
        System.out.println("Max int: " + findMax(intArr));
        System.out.println("Max str: " + findMax(strArr));

        // Bounded types
        System.out.println("\n=== Bounded Types ===");
        List<Integer> ints = List.of(1, 2, 3, 4, 5);
        List<Double> doubles = List.of(1.5, 2.5, 3.5);
        System.out.println("Sum of ints: " + sum(ints));
        System.out.println("Sum of doubles: " + sum(doubles));
        // List<String> strs = List.of("a", "b");
        // sum(strs); // ❌ String is not a Number!

        // Wildcards
        System.out.println("\n=== Wildcards ===");
        System.out.print("Ints: "); printList(ints);
        System.out.print("Doubles: "); printList(doubles);
        System.out.println("Sum wildcard: " + sumWildcard(ints));

        List<Number> numbers = new ArrayList<>();
        addIntegers(numbers);
        System.out.println("After addIntegers: " + numbers);

        /*
         * ══════════════════════════════════════
         * WILDCARD RULES (PECS):
         * Producer Extends, Consumer Super
         * ══════════════════════════════════════
         * ? extends T → READ from (producer)
         * ? super T   → WRITE to (consumer)
         * ?           → READ only (as Object)
         * 
         * TYPE ERASURE:
         * At runtime, Box<String> and Box<Integer> are both just Box.
         * Generics are a COMPILE-TIME feature only.
         */
    }
}
