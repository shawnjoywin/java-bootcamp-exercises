package arrays;

/**
 * Exercise 18: ReverseArray
 *
 * Problem:
 *   Take an int array and reverse the order of its elements in place,
 *   then show the array before and after the reversal.
 *
 * Approach:
 *   Use two pointers: left starts at the front, right starts at the end.
 *   Swap the two values, then move left forward and right backward.
 *   Stop when the pointers meet in the middle (left < right).
 *   "In place" means we change the same array instead of making a new one.
 *
 * Sample input / output:
 *   Input:  numbers = {10, 20, 30, 40, 50}
 *   Output: Before: [10, 20, 30, 40, 50]
 *           After:  [50, 40, 30, 20, 10]
 */
public class ReverseArray {

    public static void main(String[] args) {
        // Hardcoded sample array so the program runs right away.
        // (In a real program you could read these values with a Scanner.)
        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Before: " + arrayToString(numbers));

        reverseInPlace(numbers);

        System.out.println("After:  " + arrayToString(numbers));
    }

    // Reverses the given array in place using the two-pointer swap technique.
    static void reverseInPlace(int[] array) {
        // An empty or null array has nothing to reverse, so just return.
        if (array == null || array.length == 0) {
            return;
        }

        int left = 0;
        int right = array.length - 1;

        // Keep swapping until the pointers meet in the middle.
        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;

            left++;
            right--;
        }
    }

    // Builds a readable string like [10, 20, 30] from the array.
    // (We could also use java.util.Arrays.toString, but this shows the loop.)
    static String arrayToString(int[] array) {
        if (array == null) {
            return "null";
        }

        String result = "[";
        for (int i = 0; i < array.length; i++) {
            result = result + array[i];
            // Add a comma and space between numbers, but not after the last one.
            if (i < array.length - 1) {
                result = result + ", ";
            }
        }
        result = result + "]";
        return result;
    }
}
