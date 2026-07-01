package methods;

/**
 * Exercise 11: SquareCalculator
 *
 * Problem:
 *   Write a method square(int n) that returns n*n, then call it from main
 *   with a few sample numbers and print the results.
 *
 * Approach:
 *   Put the squaring logic in its own helper method so we can reuse it.
 *   In main we pick a few sample numbers (including 0 and a negative one)
 *   and print each number next to its square.
 *
 * Sample input / output:
 *   Input:  numbers = {5, 9, 0, -4, 12}
 *   Output: The square of 5 is 25
 *           The square of 9 is 81
 *           The square of 0 is 0
 *           The square of -4 is 16
 *           The square of 12 is 144
 */
public class SquareCalculator {

    public static void main(String[] args) {
        // A few sample numbers to test our square method with.
        // (In a real program you could read these with a Scanner.)
        int[] numbers = {5, 9, 0, -4, 12};

        // Loop through each number, square it, and print the result.
        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            int result = square(number);
            System.out.println("The square of " + number + " is " + result);
        }
    }

    // Returns n multiplied by itself.
    // A negative number squared becomes positive, which is correct math.
    public static int square(int n) {
        return n * n;
    }
}
