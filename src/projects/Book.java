package projects;

/**
 * Exercise 26: Book
 *
 * Problem:
 *   Create a Book class that stores a title, author and price. It should have a
 *   parameterized constructor and a copy constructor that copies all the fields
 *   from another Book. Show that a copied book is independent of the original.
 *
 * Approach:
 *   The copy constructor Book(Book other) reads each field from the given book
 *   and stores its own copy. After copying we change the copy's title and price,
 *   then print both books to prove the original was not affected.
 *
 * Sample input / output:
 *   Input:  original = ("Clean Code", "Robert Martin", 39.99)
 *   Output: Original book:
 *           Title: Clean Code, Author: Robert Martin, Price: $39.99
 *           Copy book (after changes):
 *           Title: Clean Code (2nd Edition), Author: Robert Martin, Price: $45.5
 *           Original book again:
 *           Title: Clean Code, Author: Robert Martin, Price: $39.99
 */
public class Book {

    public static void main(String[] args) {
        // Create the original book. (In a real program you could read this with a Scanner.)
        Book original = new Book("Clean Code", "Robert Martin", 39.99);

        System.out.println("Original book:");
        original.displayInfo();

        // Make a copy using the copy constructor. This is a brand new Book object
        // that starts out with the same values as the original.
        Book copy = new Book(original);

        // Now change the copy. Because it is a separate object, the original
        // should stay exactly the same.
        copy.setTitle("Clean Code (2nd Edition)");
        copy.setPrice(45.5);

        System.out.println("Copy book (after changes):");
        copy.displayInfo();

        // Print the original again to prove the two books are independent.
        System.out.println("Original book again:");
        original.displayInfo();
    }

    // Fields describing a single book
    private String title;
    private String author;
    private double price;

    // Parameterized constructor: build a book from given values
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    // Copy constructor: build a new book that copies the fields of another book
    public Book(Book other) {
        this.title = other.title;
        this.author = other.author;
        this.price = other.price;
    }

    // Print the book's details in a readable line
    public void displayInfo() {
        System.out.println("Title: " + title + ", Author: " + author + ", Price: $" + price);
    }

    // Getters and setters
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
