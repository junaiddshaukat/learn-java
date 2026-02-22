package src.collections;

import java.util.*;

/**
 * ============================================
 *  LESSON 1: Collections Framework
 * ============================================
 * 
 * Java Collections = like C++ STL containers + JS built-in methods.
 * 
 * Collection Hierarchy:
 * Iterable
 * └── Collection
 *     ├── List (ordered, duplicates allowed)
 *     │   ├── ArrayList   ← most used (like vector in C++, Array in JS)
 *     │   ├── LinkedList  ← like list in C++
 *     │   └── Vector      ← thread-safe ArrayList (legacy)
 *     ├── Set (no duplicates)
 *     │   ├── HashSet     ← most used (like unordered_set in C++)
 *     │   ├── LinkedHashSet ← maintains insertion order
 *     │   └── TreeSet     ← sorted (like set in C++)
 *     └── Queue
 *         ├── PriorityQueue  ← like priority_queue in C++
 *         └── LinkedList     ← also implements Queue
 * 
 * Map (separate hierarchy, not part of Collection):
 *     ├── HashMap    ← most used (like unordered_map in C++, Object in JS)
 *     ├── LinkedHashMap ← maintains insertion order
 *     └── TreeMap    ← sorted keys (like map in C++)
 */
public class CollectionsFramework {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. ARRAYLIST (Dynamic array)
        // ──────────────────────────────────────
        System.out.println("=== ArrayList ===");

        ArrayList<String> fruits = new ArrayList<>();  // Diamond operator <>
        // List<String> fruits = new ArrayList<>();    // Better: program to interface

        // Add elements
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Banana");  // Duplicates allowed!
        System.out.println("List: " + fruits);

        // Access
        System.out.println("Get(1): " + fruits.get(1));       // Banana
        System.out.println("Size: " + fruits.size());          // 4
        System.out.println("Contains Banana: " + fruits.contains("Banana")); // true
        System.out.println("Index of Cherry: " + fruits.indexOf("Cherry"));  // 2

        // Modify
        fruits.set(0, "Avocado");         // Replace
        fruits.remove("Banana");           // Remove first occurrence
        fruits.remove(0);                  // Remove by index
        System.out.println("After modifications: " + fruits);

        // Iterate
        System.out.println("For-each:");
        for (String fruit : fruits) {
            System.out.println("  " + fruit);
        }

        // Sort
        fruits.add("Elderberry");
        fruits.add("Apricot");
        Collections.sort(fruits);
        System.out.println("Sorted: " + fruits);

        // ──────────────────────────────────────
        // 2. LINKEDLIST
        // ──────────────────────────────────────
        System.out.println("\n=== LinkedList ===");
        LinkedList<Integer> linked = new LinkedList<>();
        linked.add(10);
        linked.add(20);
        linked.add(30);
        linked.addFirst(5);     // O(1) at head
        linked.addLast(35);     // O(1) at tail
        System.out.println("LinkedList: " + linked);
        System.out.println("First: " + linked.getFirst());
        System.out.println("Last: " + linked.getLast());

        // ──────────────────────────────────────
        // 3. HASHSET (No duplicates, no order)
        // ──────────────────────────────────────
        System.out.println("\n=== HashSet ===");
        Set<String> colors = new HashSet<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Green");
        colors.add("Red");     // Duplicate — ignored!
        System.out.println("Set: " + colors);  // Order may vary
        System.out.println("Size: " + colors.size());  // 3
        System.out.println("Contains Red: " + colors.contains("Red"));

        // ──────────────────────────────────────
        // 4. HASHMAP (Key-Value pairs)
        // ──────────────────────────────────────
        System.out.println("\n=== HashMap ===");
        Map<String, Integer> ages = new HashMap<>();
        ages.put("Alice", 25);
        ages.put("Bob", 30);
        ages.put("Charlie", 35);
        ages.put("Alice", 26);   // Overwrites previous value!

        System.out.println("Map: " + ages);
        System.out.println("Alice's age: " + ages.get("Alice"));     // 26
        System.out.println("Size: " + ages.size());                   // 3
        System.out.println("Has Bob: " + ages.containsKey("Bob"));   // true
        System.out.println("Has age 30: " + ages.containsValue(30)); // true

        // Get with default value (like JS ?? operator)
        int unknownAge = ages.getOrDefault("Unknown", -1);
        System.out.println("Unknown person: " + unknownAge); // -1

        // Iterate a Map
        System.out.println("\nIterating Map:");
        for (Map.Entry<String, Integer> entry : ages.entrySet()) {
            System.out.println("  " + entry.getKey() + " → " + entry.getValue());
        }

        // Shorter with forEach + lambda (Java 8+)
        ages.forEach((name, age) -> System.out.println("  " + name + " is " + age));

        // ──────────────────────────────────────
        // 5. QUEUE & STACK
        // ──────────────────────────────────────
        System.out.println("\n=== Queue (FIFO) ===");
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");   // Enqueue
        queue.offer("Second");
        queue.offer("Third");
        System.out.println("Queue: " + queue);
        System.out.println("Peek: " + queue.peek());    // First (doesn't remove)
        System.out.println("Poll: " + queue.poll());     // First (removes)
        System.out.println("After poll: " + queue);

        System.out.println("\n=== Stack (LIFO) ===");
        // Option 1: Stack class (legacy)
        // Option 2: ArrayDeque (recommended)
        Deque<String> stack = new ArrayDeque<>();
        stack.push("Bottom");   // Push
        stack.push("Middle");
        stack.push("Top");
        System.out.println("Stack: " + stack);
        System.out.println("Peek: " + stack.peek());    // Top
        System.out.println("Pop: " + stack.pop());       // Top
        System.out.println("After pop: " + stack);

        // ──────────────────────────────────────
        // 6. USEFUL COLLECTIONS METHODS
        // ──────────────────────────────────────
        System.out.println("\n=== Collections Utility ===");
        List<Integer> nums = new ArrayList<>(Arrays.asList(5, 3, 8, 1, 9, 2));

        Collections.sort(nums);
        System.out.println("Sorted: " + nums);

        Collections.reverse(nums);
        System.out.println("Reversed: " + nums);

        Collections.shuffle(nums);
        System.out.println("Shuffled: " + nums);

        System.out.println("Max: " + Collections.max(nums));
        System.out.println("Min: " + Collections.min(nums));
        System.out.println("Frequency of 5: " + Collections.frequency(nums, 5));

        // Unmodifiable (immutable) collections
        List<String> immutable = List.of("A", "B", "C");  // Java 9+
        Map<String, Integer> immutableMap = Map.of("X", 1, "Y", 2);
        // immutable.add("D"); // ❌ UnsupportedOperationException!
        System.out.println("Immutable list: " + immutable);
        System.out.println("Immutable map: " + immutableMap);
    }
}
