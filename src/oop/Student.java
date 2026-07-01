package oop;

/**
 * Exercise 22: Student
 *
 * Problem:
 *   Build a Student class that keeps its data private (name, age, grade) and
 *   only lets you change it through getters and setters that validate the input.
 *
 * Approach:
 *   Make the fields private so they can't be set directly from outside.
 *   In the setters, check that age is positive and grade is between 0 and 100.
 *   If a value is invalid, print a message and leave the old value unchanged.
 *   In main we set good values, then try a bad one to show the validation works.
 *
 * Sample input / output:
 *   Input:  name = "Anna", age = 20, grade = 88, then try grade = 150 (invalid)
 *   Output:
 *     Student created with valid values.
 *     Invalid grade: 150 (grade must be between 0 and 100)
 *     Name: Anna
 *     Age: 20
 *     Grade: 88
 */
public class Student {

    public static void main(String[] args) {
        // Hardcoded sample values.
        // (In a real program you could read these with a Scanner.)
        String sampleName = "Anna";
        int sampleAge = 20;
        int sampleGrade = 88;
        int badGrade = 150;

        // Create a student and fill it in through the setters so the
        // validation runs on every value.
        Student student = new Student();
        student.setName(sampleName);
        student.setAge(sampleAge);
        student.setGrade(sampleGrade);
        System.out.println("Student created with valid values.");

        // Now try an invalid grade. The setter should reject it and keep
        // the previous grade (88) instead of crashing.
        student.setGrade(badGrade);

        // Print everything back using the getters.
        System.out.println("Name: " + student.getName());
        System.out.println("Age: " + student.getAge());
        System.out.println("Grade: " + student.getGrade());
    }

    // Private fields - the whole point of this exercise is encapsulation,
    // so nothing outside this class can touch them directly.
    private String name;
    private int age;
    private int grade;

    // --- name ---
    public String getName() {
        return name;
    }

    public void setName(String name) {
        // A name should not be empty. If it is, we keep the old value.
        if (name == null || name.length() == 0) {
            System.out.println("Invalid name: name cannot be empty");
            return;
        }
        this.name = name;
    }

    // --- age ---
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        // Age has to be a positive number.
        if (age <= 0) {
            System.out.println("Invalid age: " + age + " (age must be positive)");
            return;
        }
        this.age = age;
    }

    // --- grade ---
    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        // Grade is a percentage-style score, so it must stay in 0..100.
        if (grade < 0 || grade > 100) {
            System.out.println("Invalid grade: " + grade + " (grade must be between 0 and 100)");
            return;
        }
        this.grade = grade;
    }
}
