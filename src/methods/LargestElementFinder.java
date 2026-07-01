package methods;

/**
 * Exercise 13: LargestElementFinder
 *
 * Problem:
 *   Write a method that takes an int array and returns the largest value in it.
 *   In main we pass a hardcoded array to the method and print the result.
 *
 * Approach:
 *   Assume the first element is the largest, then loop through the rest of the
 *   array. Whenever we find a bigger number, we remember it as the new largest.
 *   This shows how an array can be passed into a method as a parameter.
 *
 * Sample input / output:
 *   Input:  {12, 5, 47, 23, 8, 99, 34}
 *   Output: The largest element is: 99
 */
public class LargestElementFinder {

    public static void main(String[] args) {
        // Hardcoded sample array.
        // (In a real program you could read these values with a Scanner.)
        int[] numbers = {12, 5, 47, 23, 8, 99, 34};

        // Pass the whole array into our helper method.
        int largest = findLargest(numbers);

        System.out.println("The largest element is: " + largest);
    }

    // Returns the maximum value found in the given array.
    // Note: we assume the array is non-empty. If it were empty there would be
    // no "largest" value to return, so we guard against that just in case.
    static int findLargest(int[] numbers) {
        if (numbers.length == 0) {
            System.out.println("Array is empty, no largest element. Returning 0.");
            return 0;
        }

        // Start by guessing the first element is the largest.
        int largest = numbers[0];

        // Compare it against every other element and update when we find bigger.
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }

        return largest;
    }
}
