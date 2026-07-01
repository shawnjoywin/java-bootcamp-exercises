package fundamentals;

/**
 * Exercise 7: MultiplicationTables
 *
 * Problem:
 *   Print the multiplication table of a number from 1 to 10, with each line
 *   formatted like "7 x 1 = 7".
 *
 * Approach:
 *   Store the number we want a table for in a variable.
 *   Use a for loop that counts from 1 to 10.
 *   On each pass, multiply the number by the loop counter and print the line.
 *
 * Sample input / output:
 *   Input:  number = 7
 *   Output: Multiplication table for 7:
 *           7 x 1 = 7
 *           7 x 2 = 14
 *           7 x 3 = 21
 *           7 x 4 = 28
 *           7 x 5 = 35
 *           7 x 6 = 42
 *           7 x 7 = 49
 *           7 x 8 = 56
 *           7 x 9 = 63
 *           7 x 10 = 70
 */
public class MultiplicationTables {

    public static void main(String[] args) {
        // The number we want the multiplication table for.
        // (In a real program you could read this with a Scanner.)
        int number = 7;

        System.out.println("Multiplication table for " + number + ":");

        // Loop from 1 to 10 and print each line of the table.
        for (int i = 1; i <= 10; i++) {
            int result = number * i;
            System.out.println(number + " x " + i + " = " + result);
        }
    }
}
