package fundamentals;

/**
 * Exercise 3: EvenOrOdd
 *
 * Problem:
 *   Take a number and decide whether it is even or odd, then print the result.
 *
 * Approach:
 *   A number is even when it divides by 2 with no remainder.
 *   So I use the modulo operator: if (number % 2 == 0) it's even, otherwise it's odd.
 *   This works for negative numbers too, since (-4 % 2) is still 0.
 *
 * Sample input / output:
 *   Input:  number = 7
 *   Output: 7 is odd.
 */
public class EvenOrOdd {

    public static void main(String[] args) {
        // Hardcoded sample value.
        // (In a real program you could read this with a Scanner.)
        int number = 7;

        // The remainder when dividing by 2 tells us even or odd.
        if (number % 2 == 0) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
    }
}
