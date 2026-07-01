package projects;

/**
 * Exercise 27: Laptop
 *
 * Problem:
 *   Create a Laptop class with fields brand, ram and price, plus a copy
 *   constructor. Make an original laptop, copy it, change the copy, and show
 *   that the original stays the same so the two objects are independent.
 *
 * Approach:
 *   The copy constructor reads the values from another Laptop and stores them
 *   in the new object. Since brand is a String and ram/price are primitives,
 *   copying just gives each object its own separate values.
 *   In main we change the copy's fields and print both to prove the original
 *   was not affected.
 *
 * Sample input / output:
 *   Input:  original = brand "Dell", ram 8, price 750.0
 *           copy then changed to brand "HP", ram 16, price 950.0
 *   Output: Original laptop:
 *           Brand: Dell, RAM: 8 GB, Price: $750.0
 *           Copy laptop:
 *           Brand: HP, RAM: 16 GB, Price: $950.0
 *           The original was not changed, so the objects are independent.
 */
public class Laptop {

    // Fields describing one laptop.
    private String brand;
    private int ram;      // in gigabytes
    private double price;

    // Normal constructor used to build the first laptop.
    public Laptop(String brand, int ram, double price) {
        this.brand = brand;
        this.ram = ram;
        this.price = price;
    }

    // Copy constructor: builds a new Laptop from an existing one.
    // It copies each value into this new object, so they don't share state.
    public Laptop(Laptop other) {
        this.brand = other.brand;
        this.ram = other.ram;
        this.price = other.price;
    }

    // Getters and setters so we can read and change the fields.
    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // Helper to print a laptop in a readable way.
    public void printDetails() {
        System.out.println("Brand: " + brand + ", RAM: " + ram + " GB, Price: $" + price);
    }

    public static void main(String[] args) {
        // (In a real program you could read these values with a Scanner.)
        Laptop original = new Laptop("Dell", 8, 750.0);

        // Make an independent copy using the copy constructor.
        Laptop copy = new Laptop(original);

        // Now change the copy. This should NOT touch the original.
        copy.setBrand("HP");
        copy.setRam(16);
        copy.setPrice(950.0);

        System.out.println("Original laptop:");
        original.printDetails();

        System.out.println("Copy laptop:");
        copy.printDetails();

        System.out.println("The original was not changed, so the objects are independent.");
    }
}
