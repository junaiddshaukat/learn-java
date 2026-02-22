package src.lambdasstreams;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;

/**
 * ============================================
 *  LESSON 1: Lambda Expressions & Streams
 * ============================================
 * 
 * Lambdas (Java 8+) = like arrow functions in JS.
 * Streams = like JS .map().filter().reduce() on arrays.
 * 
 * JS:   (a, b) => a + b
 * Java: (a, b) -> a + b
 * C++:  [](int a, int b) { return a + b; }
 */
public class LambdasAndStreams {
    public static void main(String[] args) {

        // ──────────────────────────────────────
        // 1. LAMBDA EXPRESSIONS
        // ──────────────────────────────────────
        System.out.println("=== Lambda Basics ===");

        // Old way (anonymous class):
        Runnable oldWay = new Runnable() {
            @Override
            public void run() {
                System.out.println("Old way");
            }
        };
        oldWay.run();

        // Lambda way:
        Runnable newWay = () -> System.out.println("Lambda way!");
        newWay.run();

        // With parameters:
        Comparator<String> byLength = (a, b) -> a.length() - b.length();
        List<String> names = new ArrayList<>(List.of("Charlie", "Al", "Bob"));
        names.sort(byLength);
        System.out.println("Sorted by length: " + names);

        // ──────────────────────────────────────
        // 2. FUNCTIONAL INTERFACES
        // ──────────────────────────────────────
        System.out.println("\n=== Functional Interfaces ===");

        // Predicate<T> → boolean (for filtering)
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("4 is even: " + isEven.test(4));   // true
        System.out.println("7 is even: " + isEven.test(7));   // false

        // Function<T, R> → transforms T to R (like .map)
        Function<String, Integer> toLength = s -> s.length();
        System.out.println("Length of 'Hello': " + toLength.apply("Hello")); // 5

        // Consumer<T> → accepts T, returns nothing (side effects)
        Consumer<String> printer = s -> System.out.println("  → " + s);
        printer.accept("Consumed!");

        // Supplier<T> → no input, produces T
        Supplier<Double> randomNum = () -> Math.random();
        System.out.println("Random: " + randomNum.get());

        // BiFunction<T, U, R> → two inputs, one output
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println("3 + 5 = " + add.apply(3, 5));

        // ──────────────────────────────────────
        // 3. METHOD REFERENCES (shorthand for lambdas)
        // ──────────────────────────────────────
        System.out.println("\n=== Method References ===");

        // Static method reference
        Function<String, Integer> parseInt = Integer::parseInt;
        System.out.println("Parsed: " + parseInt.apply("42"));

        // Instance method reference
        Function<String, String> toUpper = String::toUpperCase;
        System.out.println("Upper: " + toUpper.apply("hello"));

        // List forEach with method reference
        List.of("A", "B", "C").forEach(System.out::println);

        // ──────────────────────────────────────
        // 4. STREAMS API
        // ──────────────────────────────────────
        System.out.println("\n=== Streams ===");

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Filter (like JS .filter)
        List<Integer> evens = numbers.stream()
            .filter(n -> n % 2 == 0)
            .collect(Collectors.toList());
        System.out.println("Evens: " + evens);

        // Map (like JS .map)
        List<Integer> squared = numbers.stream()
            .map(n -> n * n)
            .collect(Collectors.toList());
        System.out.println("Squared: " + squared);

        // Reduce (like JS .reduce)
        int sum = numbers.stream()
            .reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        // Chaining (like JS chaining!)
        // JS: numbers.filter(n => n > 3).map(n => n * 2).reduce((a,b) => a+b)
        int result = numbers.stream()
            .filter(n -> n > 3)
            .map(n -> n * 2)
            .reduce(0, Integer::sum);
        System.out.println("filter>3, *2, sum: " + result);

        // ──────────────────────────────────────
        // 5. MORE STREAM OPERATIONS
        // ──────────────────────────────────────
        System.out.println("\n=== More Stream Ops ===");

        List<String> words = List.of("Hello", "World", "Java", "Stream", "API", "Hello");

        // Distinct (remove duplicates)
        System.out.println("Distinct: " + words.stream().distinct().collect(Collectors.toList()));

        // Sorted
        System.out.println("Sorted: " + words.stream().sorted().collect(Collectors.toList()));

        // Limit & Skip
        System.out.println("First 3: " + words.stream().limit(3).collect(Collectors.toList()));
        System.out.println("Skip 2: " + words.stream().skip(2).collect(Collectors.toList()));

        // Count
        long count = words.stream().filter(w -> w.length() > 4).count();
        System.out.println("Words > 4 chars: " + count);

        // anyMatch, allMatch, noneMatch
        System.out.println("Any starts with H: " + words.stream().anyMatch(w -> w.startsWith("H")));
        System.out.println("All > 2 chars: " + words.stream().allMatch(w -> w.length() > 2));

        // findFirst
        Optional<String> first = words.stream().filter(w -> w.startsWith("J")).findFirst();
        System.out.println("First starting with J: " + first.orElse("None"));

        // Joining strings
        String joined = words.stream().collect(Collectors.joining(", "));
        System.out.println("Joined: " + joined);

        // Grouping
        Map<Integer, List<String>> byLength = words.stream()
            .collect(Collectors.groupingBy(String::length));
        System.out.println("Grouped by length: " + byLength);

        // ──────────────────────────────────────
        // 6. OPTIONAL (Java 8+)
        // ──────────────────────────────────────
        System.out.println("\n=== Optional ===");
        Optional<String> optional = Optional.of("Hello");
        Optional<String> emptyOpt = Optional.empty();

        System.out.println("Has value: " + optional.isPresent());    // true
        System.out.println("Value: " + optional.get());               // Hello
        System.out.println("OrElse: " + emptyOpt.orElse("Default")); // Default

        optional.ifPresent(val -> System.out.println("Present: " + val));

        // Optional with streams
        String result2 = optional
            .map(String::toUpperCase)
            .filter(s -> s.length() > 3)
            .orElse("too short");
        System.out.println("Mapped optional: " + result2);
    }
}
