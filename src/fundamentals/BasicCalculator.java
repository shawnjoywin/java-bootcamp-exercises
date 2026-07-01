package fundamentals;

/**
 * Exercise 2: BasicCalculator
 *
 * Problem:
 *   Take two numbers and print the result of the five basic arithmetic
 *   operations: sum, difference, product, quotient, and remainder.
 *
 * Approach:
 *   Store the two numbers in variables a and b.
 *   Sum, difference and product are straightforward.
 *   For quotient and remainder we must avoid dividing by zero, so we
 *   check if b is 0 first and print a warning instead of crashing.
 *
 * Sample input / output:
 *   Input:  a = 20, b = 6
 *   Output:
 *     Numbers: a = 20, b = 6
 *     Sum:        20 + 6 = 26
 *     Difference: 20 - 6 = 14
 *     Product:    20 * 6 = 120
 *     Quotient:   20 / 6 = 3
 *     Remainder:  20 % 6 = 2
 */
public class BasicCalculator {

    public static void main(String[] args) {
        // Two hardcoded numbers to work with.
        // (In a real program you could read these with a Scanner.)
        int a = 20;
        int b = 6;

        System.out.println("Numbers: a = " + a + ", b = " + b);

        // Sum, difference and product are always safe to calculate.
        int sum = a + b;
        int difference = a - b;
        int product = a * b;

        System.out.println("Sum:        " + a + " + " + b + " = " + sum);
        System.out.println("Difference: " + a + " - " + b + " = " + difference);
        System.out.println("Product:    " + a + " * " + b + " = " + product);

        // Division and remainder are only valid when b is not zero,
        // otherwise Java throws an ArithmeticException. Guard against it.
        if (b == 0) {
            System.out.println("Quotient:   cannot divide by zero!");
            System.out.println("Remainder:  cannot divide by zero!");
        } else {
            int quotient = a / b;     // integer division drops the fraction
            int remainder = a % b;    // what is left over after dividing
            System.out.println("Quotient:   " + a + " / " + b + " = " + quotient);
            System.out.println("Remainder:  " + a + " % " + b + " = " + remainder);
        }
    }
}
