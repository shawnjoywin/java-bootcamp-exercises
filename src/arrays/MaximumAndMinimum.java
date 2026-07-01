package arrays;

/**
 * Exercise 16: MaximumAndMinimum
 *
 * Problem:
 *   Given a hardcoded int array, find both the largest and the smallest value
 *   in the array and print them.
 *
 * Approach:
 *   Start by assuming the first element is both the max and the min.
 *   Then loop through the array one time, and on each step update max if we
 *   find a bigger number and update min if we find a smaller number.
 *   Looping once lets us track both values together.
 *
 * Sample input / output:
 *   Input:  numbers = {23, 7, 91, 4, 56, 18, 42}
 *   Output: Array: [23, 7, 91, 4, 56, 18, 42]
 *           Maximum value: 91
 *           Minimum value: 4
 */
public class MaximumAndMinimum {

    public static void main(String[] args) {
        // Hardcoded sample data.
        // (In a real program you could read these numbers with a Scanner.)
        int[] numbers = {23, 7, 91, 4, 56, 18, 42};

        // Validation: we cannot find a max/min if there are no numbers.
        if (numbers.length == 0) {
            System.out.println("The array is empty, so there is no maximum or minimum.");
            return;
        }

        // Print the array first so the output is easy to read.
        System.out.print("Array: [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");

        // Assume the first element is both the largest and smallest to begin with.
        int largest = numbers[0];
        int smallest = numbers[0];

        // Loop through the rest of the array just once, tracking both values.
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
            if (numbers[i] < smallest) {
                smallest = numbers[i];
            }
        }

        System.out.println("Maximum value: " + largest);
        System.out.println("Minimum value: " + smallest);
    }
}
