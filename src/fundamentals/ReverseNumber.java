package fundamentals;

/**
 * Exercise 10: ReverseNumber
 *
 * Problem:
 *   Take an integer and reverse the order of its digits (for example 12345 -> 54321).
 *   Negative numbers should stay negative (for example -123 -> -321).
 *
 * Approach:
 *   Remember the sign and work with the absolute value of the number.
 *   In a loop, pull off the last digit with % 10 and add it to the result,
 *   then drop that digit from the number with / 10. Repeat until nothing is left.
 *   Finally put the sign back on the reversed result.
 *
 * Sample input / output:
 *   Input:  12345
 *   Output: Original number: 12345
 *           Reversed number: 54321
 */
public class ReverseNumber {

    public static void main(String[] args) {
        // Hardcoded sample value.
        // (In a real program you could read this with a Scanner.)
        int number = 12345;

        int reversed = reverse(number);

        System.out.println("Original number: " + number);
        System.out.println("Reversed number: " + reversed);
    }

    // Reverses the digits of the given number, keeping the sign for negatives.
    public static int reverse(int number) {
        // Figure out whether the number is negative, then work with the
        // positive version so the % 10 / / 10 math stays simple.
        boolean isNegative = number < 0;
        int remaining = number;
        if (isNegative) {
            remaining = -remaining;
        }

        int result = 0;
        while (remaining > 0) {
            int lastDigit = remaining % 10;   // grab the last digit
            result = result * 10 + lastDigit; // shift result left and append it
            remaining = remaining / 10;       // remove the last digit
        }

        // Put the sign back if the original number was negative.
        if (isNegative) {
            result = -result;
        }

        return result;
    }
}
