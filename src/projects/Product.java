package projects;

/**
 * Exercise 29: Product
 *
 * Problem:
 *   Build a simple Product class that stores a name, price, and quantity.
 *   We want to create one product, make a copy of it, change the copy's
 *   quantity, and then compare the total value of both products.
 *
 * Approach:
 *   Give the class a normal (parameterized) constructor and a copy constructor
 *   that builds a new Product from an existing one. A totalValue() method
 *   returns price * quantity. In main we build a product, copy it, tweak the
 *   copy, and print each total so we can see they are independent.
 *
 * Sample input / output:
 *   Input:  name="Notebook", price=2.50, quantity=4 (copy quantity changed to 10)
 *   Output: Original product: Notebook | price=2.5 | quantity=4 | total=10.0
 *           Copied product:   Notebook | price=2.5 | quantity=10 | total=25.0
 */
public class Product {

    // Fields that describe a single product.
    private String name;
    private double price;
    private int quantity;

    // Parameterized constructor: builds a product from given values.
    public Product(String name, double price, int quantity) {
        this.name = name;
        // Basic validation: a price or quantity should not be negative.
        if (price < 0) {
            System.out.println("Warning: negative price given, using 0 instead.");
            this.price = 0;
        } else {
            this.price = price;
        }
        if (quantity < 0) {
            System.out.println("Warning: negative quantity given, using 0 instead.");
            this.quantity = 0;
        } else {
            this.quantity = quantity;
        }
    }

    // Copy constructor: makes a brand new product with the same values as another.
    // Changing the copy later must NOT affect the original.
    public Product(Product other) {
        this.name = other.name;
        this.price = other.price;
        this.quantity = other.quantity;
    }

    // Getters and setters so we can read and update fields from outside.
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            System.out.println("Warning: cannot set a negative price.");
            return;
        }
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity < 0) {
            System.out.println("Warning: cannot set a negative quantity.");
            return;
        }
        this.quantity = quantity;
    }

    // The total value of this product is simply price multiplied by quantity.
    public double totalValue() {
        return price * quantity;
    }

    public static void main(String[] args) {
        // Hardcoded sample values so the program runs immediately.
        // (In a real program you could read these with a Scanner.)
        Product original = new Product("Notebook", 2.50, 4);

        // Make an independent copy using the copy constructor.
        Product copy = new Product(original);

        // Change only the copy's quantity. The original should stay the same.
        copy.setQuantity(10);

        // Print both totals so we can confirm they are separate objects.
        System.out.println("Original product: " + original.getName()
                + " | price=" + original.getPrice()
                + " | quantity=" + original.getQuantity()
                + " | total=" + original.totalValue());

        System.out.println("Copied product:   " + copy.getName()
                + " | price=" + copy.getPrice()
                + " | quantity=" + copy.getQuantity()
                + " | total=" + copy.totalValue());
    }
}
