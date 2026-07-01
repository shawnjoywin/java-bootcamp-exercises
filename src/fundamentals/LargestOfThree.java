package fundamentals;

/**
 * Exercise 4: LargestOfThree
 *
 * Problem:
 *   Given three numbers, figure out which one is the largest and print it.
 *
 * Approach:
 *   I compare the numbers with if/else instead of using Math.max.
 *   First I check if the first number is bigger than both others, then the
 *   second, otherwise it must be the third one.
 *
 * Sample input / output:
 *   Input:  first = 12, second = 45, third = 27
 *   Output: The three numbers are: 12, 45, 27
 *           The largest number is: 45
 */
public class LargestOfThree {

    public static void main(String[] args) {
        // Hardcoded sample values so the program runs right away.
        // (In a real program you could read these with a Scanner.)
        int first = 12;
        int second = 45;
        int third = 27;

        System.out.println("The three numbers are: " + first + ", " + second + ", " + third);

        int largest;

        // Check each number against the other two using if/else.
        // The >= keeps it working even when some numbers are equal.
        if (first >= second && first >= third) {
            largest = first;
        } else if (second >= first && second >= third) {
            largest = second;
        } else {
            // If we got here, the third number must be the biggest.
            largest = third;
        }

        System.out.println("The largest number is: " + largest);
    }
}
