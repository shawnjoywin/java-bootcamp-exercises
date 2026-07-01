package projects;

/**
 * Exercise 28: Person
 *
 * Problem:
 *   Create a Person class with name and age, plus a copy constructor.
 *   Make a copy of a person, change the copy, and show the original stays the same.
 *
 * Approach:
 *   Give Person a normal constructor and a copy constructor that takes another
 *   Person and copies its fields into the new object. Because they are separate
 *   objects, changing the copy does not affect the original.
 *
 * Sample input / output:
 *   Input:  original = Person("Alice", 30)
 *   Output: Original person: Alice, age 30
 *           Copy person:     Alice, age 30
 *           --- after changing the copy ---
 *           Original person: Alice, age 30
 *           Copy person:     Bob, age 25
 */
public class Person {

    public static void main(String[] args) {
        // Create the original person. (In a real program you could read this with a Scanner.)
        Person original = new Person("Alice", 30);

        // Make an independent copy using the copy constructor.
        Person copy = new Person(original);

        System.out.println("Original person: " + original.getName() + ", age " + original.getAge());
        System.out.println("Copy person:     " + copy.getName() + ", age " + copy.getAge());

        // Now change the copy. The original should NOT change because they are
        // two separate objects in memory.
        copy.setName("Bob");
        copy.setAge(25);

        System.out.println("--- after changing the copy ---");
        System.out.println("Original person: " + original.getName() + ", age " + original.getAge());
        System.out.println("Copy person:     " + copy.getName() + ", age " + copy.getAge());
    }

    // Fields
    private String name;
    private int age;

    // Normal constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Copy constructor: builds a new Person from an existing one by copying its fields.
    public Person(Person other) {
        this.name = other.name;
        this.age = other.age;
    }

    // Getters and setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
