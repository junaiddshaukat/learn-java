# ☕ Complete Java Course

A beginner-friendly Java course designed for developers with C++/JS background.

## How to Run

```bash
cd src/01_basics
javac HelloWorld.java
java HelloWorld
```

---

## 📚 Course Modules

### Module 01: Basics
| File | Topic |
|------|-------|
| `src/01_basics/HelloWorld.java` | Your first program, printing output |
| `src/01_basics/Comments.java` | Single-line, multi-line, Javadoc comments |
| `src/01_basics/Variables.java` | Variables, constants, naming rules, var keyword |
| `src/01_basics/UserInput.java` | Scanner class, reading user input |
| `src/01_basics/TypeCasting.java` | Widening, narrowing, string↔number conversions |

### Module 02: Data Types
| File | Topic |
|------|-------|
| `src/02_datatypes/PrimitiveTypes.java` | All 8 primitive types, sizes, ranges, literals |
| `src/02_datatypes/NonPrimitiveTypes.java` | Strings, Wrapper classes, Arrays, null |

### Module 03: Operators
| File | Topic |
|------|-------|
| `src/03_operators/ArithmeticOperators.java` | Arithmetic, unary, assignment, Math class |
| `src/03_operators/ComparisonLogical.java` | Comparison, logical, bitwise, ternary, instanceof |

### Module 04: Control Flow
| File | Topic |
|------|-------|
| `src/04_control_flow/IfElse.java` | If, if-else, nested if, common mistakes |
| `src/04_control_flow/SwitchStatement.java` | Switch, string switch, enhanced switch (Java 14+) |

### Module 05: Loops
| File | Topic |
|------|-------|
| `src/05_loops/Loops.java` | For, while, do-while, for-each, break/continue, labels |
| `src/05_loops/LoopPractice.java` | 8 practice problems with solutions |

### Module 06: Arrays
| File | Topic |
|------|-------|
| `src/06_arrays/ArrayBasics.java` | 1D/2D arrays, Arrays utility, common operations |

### Module 07: Strings
| File | Topic |
|------|-------|
| `src/07_strings/StringBasics.java` | String methods, StringBuilder, text blocks |

### Module 08: Methods
| File | Topic |
|------|-------|
| `src/08_methods/Methods.java` | Parameters, return, overloading, varargs, recursion |

### Module 09: OOP (Object-Oriented Programming)
| File | Topic |
|------|-------|
| `src/09_oop/ClassesAndObjects.java` | Classes, objects, constructors, toString |
| `src/09_oop/Encapsulation.java` | Access modifiers, getters/setters, validation |
| `src/09_oop/Inheritance.java` | extends, super, method overriding, polymorphism |
| `src/09_oop/AbstractAndInterfaces.java` | Abstract classes, interfaces, multiple interfaces |
| `src/09_oop/StaticFinalEnums.java` | static, final, enums with methods |

### Module 10: Exception Handling
| File | Topic |
|------|-------|
| `src/10_exceptions/ExceptionHandling.java` | try-catch, finally, throw, custom exceptions |

### Module 11: Collections
| File | Topic |
|------|-------|
| `src/11_collections/CollectionsFramework.java` | ArrayList, LinkedList, HashSet, HashMap, Queue, Stack |

### Module 12: Generics
| File | Topic |
|------|-------|
| `src/12_generics/Generics.java` | Generic classes, methods, bounds, wildcards, PECS |

### Module 13: File I/O
| File | Topic |
|------|-------|
| `src/13_fileio/FileIO.java` | Read/write files, NIO, BufferedReader/Writer |

### Module 14: Lambdas & Streams
| File | Topic |
|------|-------|
| `src/14_lambdas_streams/LambdasAndStreams.java` | Lambda expressions, functional interfaces, Stream API, Optional |

### Module 15: Multithreading
| File | Topic |
|------|-------|
| `src/15_multithreading/Multithreading.java` | Thread, Runnable, synchronization, race conditions |

---

## 🗺️ Recommended Learning Order

```
01_basics → 02_datatypes → 03_operators → 04_control_flow → 05_loops
→ 06_arrays → 07_strings → 08_methods → 09_oop → 10_exceptions
→ 11_collections → 12_generics → 13_fileio → 14_lambdas_streams → 15_multithreading
```

## 💡 Tips

- **Read each file top-to-bottom** — they're designed as tutorials with comments
- **Run each file** to see the output
- **Modify and experiment** — break things to learn!
- Each file has a **C++/JS comparison** where relevant
- ⚠️ marks = common gotchas and mistakes
- 📌 Every file is self-contained and runnable

## 🔧 Quick Reference: C++ → Java

| C++ | Java |
|-----|------|
| `cout << "hi"` | `System.out.println("hi")` |
| `cin >> x` | `Scanner sc = new Scanner(System.in); x = sc.nextInt()` |
| `#include <vector>` | `import java.util.ArrayList` |
| `vector<int>` | `ArrayList<Integer>` |
| `class Dog : public Animal` | `class Dog extends Animal` |
| `virtual void speak() = 0` | `abstract void speak()` |
| `template<typename T>` | `class Box<T>` |
| `delete ptr` | Garbage collected (automatic) |
| `nullptr` | `null` |

## 🔧 Quick Reference: JS → Java

| JS | Java |
|----|------|
| `console.log()` | `System.out.println()` |
| `let/const` | `int/String/final` |
| `===` | `.equals()` for objects |
| `arr.push()` | `list.add()` |
| `arr.length` | `arr.length` (array) / `list.size()` (List) |
| `(a, b) => a + b` | `(a, b) -> a + b` |
| `arr.filter().map()` | `list.stream().filter().map()` |
| `async/await` | `CompletableFuture` |
| `class extends` | `class extends` (same!) |
