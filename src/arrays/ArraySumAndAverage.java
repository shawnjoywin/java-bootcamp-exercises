package arrays;

/**
 * Exercise 17: ArraySumAndAverage
 *
 * Problem:
 *   Given a hardcoded array of integers, compute the total sum and the average
 *   of all the numbers, then print both results.
 *
 * Approach:
 *   Loop through the array once and keep adding each number to a running total.
 *   The sum is an int, but the average needs decimals, so we cast the sum to
 *   double before dividing by the array length.
 *   We also check for an empty array first so we don't divide by zero.
 *
 * Sample input / output:
 *   Input:  numbers = {10, 20, 30, 40, 55}
 *   Output: Sum of the numbers: 155
 *           Average of the numbers: 31.0
 */
public class ArraySumAndAverage {

    public static void main(String[] args) {
        // Hardcoded sample data.
        // (In a real program you could read these values with a Scanner.)
        int[] numbers = {10, 20, 30, 40, 55};

        // Guard against an empty array so we never divide by zero.
        if (numbers.length == 0) {
            System.out.println("The array is empty, nothing to calculate.");
            return;
        }

        // Add up every element using a simple loop.
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum = sum + numbers[i];
        }

        // Cast the sum to double so the division keeps the decimal part.
        // If we divided two ints we would lose the fraction.
        double average = (double) sum / numbers.length;

        System.out.println("Sum of the numbers: " + sum);
        System.out.println("Average of the numbers: " + average);
    }
}
