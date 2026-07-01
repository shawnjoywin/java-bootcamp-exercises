package fundamentals;

/**
 * Exercise 1: HelloWorld
 *
 * Problem:
 *   Print "Hello, World!" and one friendly intro line. This is the classic
 *   first program every beginner writes to make sure Java is working.
 *
 * Approach:
 *   Use System.out.println to print two separate lines to the console.
 *   The first line is the traditional greeting, the second is a short
 *   friendly message to confirm the program ran.
 *
 * Sample input / output:
 *   Input:  (none - this program takes no input)
 *   Output: Hello, World!
 *           Welcome to my Java Bootcamp journey!
 */
public class HelloWorld {

    public static void main(String[] args) {
        // The classic first program: just print a message to the screen.
        // println adds a new line at the end, so each call prints on its own line.
        System.out.println("Hello, World!");
        System.out.println("Welcome to my Java Bootcamp journey!");
    }
}
