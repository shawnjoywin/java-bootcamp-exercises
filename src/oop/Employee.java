package oop;

/**
 * Exercise 25: Employee
 *
 * Problem:
 *   Build an Employee class that shows constructor overloading. We want to be able
 *   to create an employee with no info, with just a name, or with full details.
 *
 * Approach:
 *   Write three constructors that all set the same fields (name, salary, department).
 *   The simpler constructors call the full one using this(...) so the default values
 *   live in only one place. A displayInfo() method prints each employee neatly.
 *
 * Sample input / output:
 *   Input:  e1 = no-arg, e2 = name "Alice", e3 = "Bob", 55000.0, "Engineering"
 *   Output: Employee Information:
 *           Name: Unknown
 *           Salary: 0.0
 *           Department: Unassigned
 *           ---------------------------
 *           Employee Information:
 *           Name: Alice
 *           Salary: 30000.0
 *           Department: Unassigned
 *           ---------------------------
 *           Employee Information:
 *           Name: Bob
 *           Salary: 55000.0
 *           Department: Engineering
 *           ---------------------------
 */
public class Employee {

    // The data each employee keeps track of.
    private String name;
    private double salary;
    private String department;

    // Constructor 1: no arguments. Use this(...) to reuse the full constructor
    // so the default values are only written once.
    public Employee() {
        this("Unknown", 0.0, "Unassigned");
    }

    // Constructor 2: name only. A brand new hire often has a starting salary
    // and no department yet, so we fill those in with sensible defaults.
    public Employee(String name) {
        this(name, 30000.0, "Unassigned");
    }

    // Constructor 3: the full constructor that actually sets the fields.
    public Employee(String name, double salary, String department) {
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    // Getters and setters in case other code needs to read or change the values.
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    // Prints this employee's details in a readable block.
    public void displayInfo() {
        System.out.println("Employee Information:");
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Department: " + department);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        // (In a real program you could read these values with a Scanner.)
        // Create one employee with each constructor to show overloading in action.
        Employee e1 = new Employee();
        Employee e2 = new Employee("Alice");
        Employee e3 = new Employee("Bob", 55000.0, "Engineering");

        // Print all three using the same displayInfo() method.
        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
    }
}
