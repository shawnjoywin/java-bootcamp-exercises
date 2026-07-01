package fundamentals;

/**
 * Exercise 8: FactorialCalculator
 *
 * Problem:
 *   Compute the factorial of a non-negative whole number (n!) using a loop.
 *   If the number is negative, print a message instead of calculating.
 *
 * Approach:
 *   Start a running product (result) at 1, then multiply it by every number
 *   from 1 up to n inside a for loop. Use long so larger results fit better.
 *   Validate first: factorial is not defined for negative numbers, and by
 *   definition 0! = 1 (the loop simply never runs, so result stays 1).
 *
 * Sample input / output:
 *   Input:  number = 5
 *   Output: The factorial of 5 is 120
 */
public class FactorialCalculator {

    public static void main(String[] args) {
        // The number we want the factorial of.
        // (In a real program you could read this with a Scanner.)
        int number = 5;

        if (number < 0) {
            // Factorial is only defined for non-negative numbers.
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long result = factorial(number);
            System.out.println("The factorial of " + number + " is " + result);
        }
    }

    // Multiplies 1 * 2 * 3 * ... * n. For n = 0 the loop body never runs,
    // so it correctly returns 1 (because 0! = 1).
    public static long factorial(int n) {
        long result = 1;
        for (int i = 1; i <= n; i++) {
            result = result * i;
        }
        return result;
    }
}
