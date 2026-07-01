package arrays;

/**
 * Exercise 19: FindDuplicates
 *
 * Problem:
 *   Find and print the duplicate values in an array of integers.
 *   Each duplicate value should only be reported once.
 *
 * Approach:
 *   Use a nested loop. For each element, compare it with every element
 *   that comes AFTER it. If we find a match, that value is a duplicate.
 *   To avoid printing the same value twice, we first check whether the
 *   current value already appeared earlier in the array. If it did, we
 *   skip it, because it was already handled by that earlier position.
 *
 * Sample input / output:
 *   Input:  numbers = {4, 2, 7, 4, 9, 2, 4, 5}
 *   Output: Array: 4 2 7 4 9 2 4 5
 *           Duplicate values found:
 *           4
 *           2
 *           No more duplicates.
 */
public class FindDuplicates {

    public static void main(String[] args) {
        // Hardcoded sample data.
        // (In a real program you could read these numbers with a Scanner.)
        int[] numbers = {4, 2, 7, 4, 9, 2, 4, 5};

        // Basic validation: nothing to do for an empty array.
        if (numbers.length == 0) {
            System.out.println("The array is empty, no duplicates to find.");
            return;
        }

        // Print the array first so the output is easy to follow.
        System.out.print("Array:");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(" " + numbers[i]);
        }
        System.out.println();

        System.out.println("Duplicate values found:");

        boolean foundAny = false;

        // Outer loop picks one element at a time.
        for (int i = 0; i < numbers.length; i++) {

            // Skip this value if it already appeared earlier in the array.
            // That earlier position would have already reported it, so this
            // check is how we avoid printing the same duplicate twice.
            boolean appearedEarlier = false;
            for (int k = 0; k < i; k++) {
                if (numbers[k] == numbers[i]) {
                    appearedEarlier = true;
                    break;
                }
            }
            if (appearedEarlier) {
                continue;
            }

            // Inner loop compares the current value with the ones after it.
            boolean isDuplicate = false;
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[j] == numbers[i]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (isDuplicate) {
                System.out.println(numbers[i]);
                foundAny = true;
            }
        }

        if (foundAny) {
            System.out.println("No more duplicates.");
        } else {
            System.out.println("No duplicates in the array.");
        }
    }
}
