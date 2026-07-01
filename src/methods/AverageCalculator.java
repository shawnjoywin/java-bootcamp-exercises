package methods;

/**
 * Exercise 15: AverageCalculator
 *
 * Problem:
 *   Write a method that takes an int array and returns the average of its values.
 *   Be careful with int/double division and handle the case of an empty array.
 *
 * Approach:
 *   Add up all the numbers in a loop into a sum.
 *   Cast the sum to double before dividing so we don't lose the decimals.
 *   If the array is empty there is nothing to average, so print a message and return 0.
 *
 * Sample input / output:
 *   Input:  numbers = {10, 20, 30, 40, 55}
 *   Output: The numbers are: 10 20 30 40 55
 *           The average is: 31.0
 *           Array is empty, cannot calculate a real average.
 *           Average of empty array: 0.0
 */
public class AverageCalculator {

    public static void main(String[] args) {
        // Hardcoded sample data so the program runs without any input.
        // (In a real program you could read these values with a Scanner.)
        int[] numbers = {10, 20, 30, 40, 55};

        // Print the numbers we are working with.
        System.out.print("The numbers are:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(" " + numbers[i]);
        }
        System.out.println();

        // Call our helper method to get the average.
        double result = average(numbers);
        System.out.println("The average is: " + result);

        // Show that the empty-array case is handled safely.
        int[] empty = {};
        double emptyResult = average(empty);
        System.out.println("Average of empty array: " + emptyResult);
    }

    // Returns the average of the numbers in the array.
    // Returns 0 for an empty array so the program doesn't divide by zero.
    public static double average(int[] numbers) {
        if (numbers.length == 0) {
            System.out.println("Array is empty, cannot calculate a real average.");
            return 0;
        }

        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        // Cast sum to double so the division keeps the fractional part.
        return (double) sum / numbers.length;
    }
}
