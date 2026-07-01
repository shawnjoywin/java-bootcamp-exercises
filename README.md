# Java Bootcamp Exercises

A personal practice repository with **30 progressive Java exercises**, written while working through the
Udemy course **"Java Bootcamp: Learn Java with 100+ Java Projects."**

The goal of this repo is **learning and understanding**, not writing the most clever or optimized code.
Each exercise is a small, self-contained program with its own `main()` method, a short problem statement,
an explanation of the approach, and sample input/output — so it can be opened in IntelliJ IDEA and run immediately.

---

## 📚 Course

- **Course:** Java Bootcamp: Learn Java with 100+ Java Projects
- **Language:** Java 17 (works on Java 11+)
- **Editor:** IntelliJ IDEA

## 📈 Learning Progress

**~40% of the course completed.**

### ✅ Topics covered so far

| Area | Topics |
|------|--------|
| **Fundamentals** | Java basics, variables & data types, operators, type casting |
| **Control flow** | Booleans & conditional statements, switch statements |
| **Methods** | Methods/functions, parameters, return values |
| **Loops & arrays** | `for`/`while` loops, arrays, looping through arrays |
| **OOP basics** | Classes & objects, constructors, copy constructors, getters & setters |

---

## 🗂️ Folder Structure

```text
java-bootcamp-exercises/
│
├── README.md
├── .gitignore
│
└── src/
    ├── fundamentals/   # Exercises 1–10  (package fundamentals)
    ├── methods/        # Exercises 11–15 (package methods)
    ├── arrays/         # Exercises 16–20 (package arrays)
    ├── oop/            # Exercises 21–25 (package oop)
    └── projects/       # Exercises 26–30 (package projects)
```

Each subfolder under `src/` is a **Java package**. The package declaration at the top of every file matches
its folder (e.g. files in `src/fundamentals/` start with `package fundamentals;`).

---

## 📝 Exercise List

### Fundamentals — `src/fundamentals/`
| # | Exercise | File |
|---|----------|------|
| 1 | Hello World | [HelloWorld.java](src/fundamentals/HelloWorld.java) |
| 2 | Basic Calculator | [BasicCalculator.java](src/fundamentals/BasicCalculator.java) |
| 3 | Even or Odd Checker | [EvenOrOdd.java](src/fundamentals/EvenOrOdd.java) |
| 4 | Largest of Three Numbers | [LargestOfThree.java](src/fundamentals/LargestOfThree.java) |
| 5 | Calculator Using Switch | [CalculatorUsingSwitch.java](src/fundamentals/CalculatorUsingSwitch.java) |
| 6 | Leap Year Checker | [LeapYearChecker.java](src/fundamentals/LeapYearChecker.java) |
| 7 | Multiplication Tables | [MultiplicationTables.java](src/fundamentals/MultiplicationTables.java) |
| 8 | Factorial Calculator | [FactorialCalculator.java](src/fundamentals/FactorialCalculator.java) |
| 9 | Prime Number Finder | [PrimeNumberFinder.java](src/fundamentals/PrimeNumberFinder.java) |
| 10 | Reverse Number | [ReverseNumber.java](src/fundamentals/ReverseNumber.java) |

### Methods — `src/methods/`
| # | Exercise | File |
|---|----------|------|
| 11 | Square Calculator | [SquareCalculator.java](src/methods/SquareCalculator.java) |
| 12 | Prime Number Method | [PrimeNumberMethod.java](src/methods/PrimeNumberMethod.java) |
| 13 | Largest Element Finder | [LargestElementFinder.java](src/methods/LargestElementFinder.java) |
| 14 | Vowel Counter | [VowelCounter.java](src/methods/VowelCounter.java) |
| 15 | Average Calculator | [AverageCalculator.java](src/methods/AverageCalculator.java) |

### Arrays — `src/arrays/`
| # | Exercise | File |
|---|----------|------|
| 16 | Maximum and Minimum in Array | [MaximumAndMinimum.java](src/arrays/MaximumAndMinimum.java) |
| 17 | Array Sum and Average | [ArraySumAndAverage.java](src/arrays/ArraySumAndAverage.java) |
| 18 | Reverse Array | [ReverseArray.java](src/arrays/ReverseArray.java) |
| 19 | Find Duplicate Elements | [FindDuplicates.java](src/arrays/FindDuplicates.java) |
| 20 | Bubble Sort | [BubbleSort.java](src/arrays/BubbleSort.java) |

### OOP Basics — `src/oop/`
| # | Exercise | File |
|---|----------|------|
| 21 | Car Class | [Car.java](src/oop/Car.java) |
| 22 | Student Class with Getters and Setters | [Student.java](src/oop/Student.java) |
| 23 | Rectangle Area and Perimeter | [Rectangle.java](src/oop/Rectangle.java) |
| 24 | Bank Account Simulator | [BankAccount.java](src/oop/BankAccount.java) |
| 25 | Employee Class with Constructors | [Employee.java](src/oop/Employee.java) |

### Constructors & Copy Constructors — `src/projects/`
| # | Exercise | File |
|---|----------|------|
| 26 | Book Class | [Book.java](src/projects/Book.java) |
| 27 | Laptop Copy Constructor | [Laptop.java](src/projects/Laptop.java) |
| 28 | Person Copy Constructor | [Person.java](src/projects/Person.java) |
| 29 | Product Class with Copy Constructor | [Product.java](src/projects/Product.java) |
| 30 | Library Management System | [LibraryManagementSystem.java](src/projects/LibraryManagementSystem.java) |

---

## ▶️ How to Run

### Option A — IntelliJ IDEA (recommended)
1. **Open** the `java-bootcamp-exercises` folder in IntelliJ (`File ▸ Open…`).
2. If IntelliJ doesn't detect it automatically, right-click the `src` folder and choose
   **Mark Directory as ▸ Sources Root** (the folder turns blue).
3. Make sure a **Project SDK** (Java 11+) is set under `File ▸ Project Structure ▸ Project`.
4. Open any exercise file and click the green ▶ **Run** arrow next to its `main()` method.

### Option B — Command line (from the repo root)

Run a single exercise:
```bash
# Compile one file into an output folder, then run it by its fully-qualified name
javac -d out src/fundamentals/HelloWorld.java
java -cp out fundamentals.HelloWorld
```

Compile and run any other exercise the same way, using `package.ClassName`:
```bash
javac -d out src/oop/BankAccount.java
java -cp out oop.BankAccount
```

Compile **everything** at once (PowerShell on Windows):
```powershell
$files = Get-ChildItem -Recurse -Filter *.java -Path src | ForEach-Object { $_.FullName }
javac -d out $files
java -cp out projects.LibraryManagementSystem
```

> Each file hardcodes its sample inputs, so every program prints output immediately with **no keyboard input required**.

---

## 💡 Key Learnings

Things that clicked while building these exercises:

- **The modulo operator (`%`) is everywhere** — even/odd checks, reversing digits, building multiplication
  tables, and looping with wrap-around all lean on it.
- **`int` vs `double` division matters.** Averages and quotients silently truncate unless you cast to `double`
  first (`(double) sum / count`).
- **Methods turn copy-pasted logic into reusable tools** — e.g. the inline prime check in exercise 9 becomes a
  clean `boolean isPrime(int n)` method in exercise 12, then gets reused in a loop.
- **Arrays are passed by reference.** Reversing or sorting an array inside a method changes the caller's array too.
- **Encapsulation = private fields + getters/setters**, and setters are the natural place to put **validation**
  (rejecting a negative age, an over-withdrawal, a negative rectangle side).
- **Constructors initialize objects**, constructor **overloading** offers several ways to build one, and a
  **copy constructor** (`new Book(otherBook)`) makes an independent duplicate instead of just sharing a reference.

---

## 🎯 Future Learning Goals

Topics still ahead in the course (to be added to this repo as I learn them):

- Inheritance, polymorphism, `super`, and method overriding
- Abstract classes and interfaces
- `static` members and the `final` keyword
- Exception handling (`try` / `catch` / `finally`, custom exceptions)
- Collections framework (`ArrayList`, `HashMap`, `HashSet`) in depth
- Generics
- File I/O
- Streams and lambda expressions
- A few larger end-to-end mini-projects

---

*This is a personal learning repository. Solutions favor clarity and understanding over cleverness, and may not
always be the most optimized approach — that's intentional.* 🙂
