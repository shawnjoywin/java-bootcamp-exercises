package projects;

import java.util.ArrayList;

/**
 * Exercise 30: LibraryManagementSystem
 *
 * Problem:
 *   Build a tiny library that can hold books, lend them out, and take them back.
 *   We add a few books, borrow one, try to borrow it again, return it, and then
 *   print the whole catalog with each book's status.
 *
 * Approach:
 *   Model the data with two static nested classes: Book (title, author, borrowed)
 *   and Library (holds an ArrayList of Book). Library has methods to add, borrow,
 *   return, and list books. Borrowing looks the book up by title and checks the
 *   borrowed flag so a book can't be borrowed twice.
 *
 * Sample input / output:
 *   Input:  3 books added; borrow "Clean Code" twice; return "Clean Code".
 *   Output:
 *     You borrowed: Clean Code
 *     Sorry, 'Clean Code' is already borrowed.
 *     You returned: Clean Code
 *
 *     === Library Catalog ===
 *     "Clean Code" by Robert Martin - Available
 *     "The Hobbit" by J.R.R. Tolkien - Available
 *     "Effective Java" by Joshua Bloch - Available
 */
public class LibraryManagementSystem {

    public static void main(String[] args) {
        // Create our library. (In a real program the books could be read with a Scanner.)
        Library library = new Library();

        // Add a few books to the catalog.
        library.addBook(new Book("Clean Code", "Robert Martin"));
        library.addBook(new Book("The Hobbit", "J.R.R. Tolkien"));
        library.addBook(new Book("Effective Java", "Joshua Bloch"));

        // Borrow a book, then try to borrow the same one again (should be refused).
        library.borrowBook("Clean Code");
        library.borrowBook("Clean Code");

        // Return the book so it becomes available again.
        library.returnBook("Clean Code");

        // Show the final state of the catalog.
        library.listBooks();
    }

    // ----- Model classes (static nested so they don't clash with the public Book
    // from exercise 26, which also lives in the "projects" package) -----

    static class Book {
        String title;
        String author;
        boolean borrowed;

        Book(String title, String author) {
            this.title = title;
            this.author = author;
            this.borrowed = false; // a new book starts on the shelf
        }
    }

    static class Library {
        ArrayList<Book> books;

        Library() {
            this.books = new ArrayList<Book>();
        }

        void addBook(Book book) {
            books.add(book);
        }

        // Find a book by its title, or return null if it isn't in the catalog.
        Book findByTitle(String title) {
            for (int i = 0; i < books.size(); i++) {
                Book current = books.get(i);
                if (current.title.equals(title)) {
                    return current;
                }
            }
            return null;
        }

        void borrowBook(String title) {
            Book book = findByTitle(title);
            if (book == null) {
                System.out.println("We don't have '" + title + "' in the catalog.");
            } else if (book.borrowed) {
                System.out.println("Sorry, '" + title + "' is already borrowed.");
            } else {
                book.borrowed = true;
                System.out.println("You borrowed: " + title);
            }
        }

        void returnBook(String title) {
            Book book = findByTitle(title);
            if (book == null) {
                System.out.println("We don't have '" + title + "' in the catalog.");
            } else if (!book.borrowed) {
                System.out.println("'" + title + "' was not borrowed.");
            } else {
                book.borrowed = false;
                System.out.println("You returned: " + title);
            }
        }

        void listBooks() {
            System.out.println();
            System.out.println("=== Library Catalog ===");
            if (books.isEmpty()) {
                System.out.println("The library has no books yet.");
                return;
            }
            for (int i = 0; i < books.size(); i++) {
                Book book = books.get(i);
                String status;
                if (book.borrowed) {
                    status = "Borrowed";
                } else {
                    status = "Available";
                }
                System.out.println("\"" + book.title + "\" by " + book.author + " - " + status);
            }
        }
    }
}
