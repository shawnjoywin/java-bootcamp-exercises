package arrays;

/**
 * Exercise 20: BubbleSort
 *
 * Problem:
 *   Sort an array of integers in ascending order using the classic bubble sort
 *   algorithm, and print the array before and after sorting.
 *
 * Approach:
 *   Use two nested loops. The outer loop runs once per pass. The inner loop walks
 *   through the array and compares each element with its neighbour, swapping them
 *   if they are out of order. After each pass the largest remaining value
 *   "bubbles" to the end, so we can shrink the inner loop range each time.
 *
 * Sample input / output:
 *   Input:  {5, 1, 4, 2, 8}
 *   Output: Before sorting: [5, 1, 4, 2, 8]
 *           After sorting:  [1, 2, 4, 5, 8]
 */
public class BubbleSort {

    public static void main(String[] args) {
        // Hardcoded sample data so the program runs without any input.
        // (In a real program you could read these numbers with a Scanner.)
        int[] numbers = {5, 1, 4, 2, 8};

        // Guard against an empty array so we do not print confusing output.
        if (numbers.length == 0) {
            System.out.println("The array is empty, nothing to sort.");
            return;
        }

        System.out.println("Before sorting: " + arrayToString(numbers));

        bubbleSort(numbers);

        System.out.println("After sorting:  " + arrayToString(numbers));
    }

    // Sorts the given array in place using bubble sort.
    public static void bubbleSort(int[] array) {
        int n = array.length;

        // Each outer pass places one more element in its final spot at the end.
        for (int pass = 0; pass < n - 1; pass++) {
            // Optional optimization: if a full pass makes no swaps, the array is
            // already sorted and we can stop early.
            boolean swapped = false;

            // We use (n - 1 - pass) because the last "pass" items are already sorted.
            for (int i = 0; i < n - 1 - pass; i++) {
                if (array[i] > array[i + 1]) {
                    // Swap the two adjacent elements using a temporary variable.
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }
    }

    // Builds a simple "[a, b, c]" style String from an int array for printing.
    public static String arrayToString(int[] array) {
        String result = "[";
        for (int i = 0; i < array.length; i++) {
            result = result + array[i];
            if (i < array.length - 1) {
                result = result + ", ";
            }
        }
        result = result + "]";
        return result;
    }
}
