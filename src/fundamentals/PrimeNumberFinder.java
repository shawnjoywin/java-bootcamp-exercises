package fundamentals;

/**
 * Exercise 9: PrimeNumberFinder
 *
 * Problem:
 *   Take a single number and decide whether it is a prime number.
 *   A prime number is a whole number greater than 1 that has no divisors
 *   other than 1 and itself.
 *
 * Approach:
 *   First handle the easy case: any number less than 2 is not prime.
 *   Then try to divide the number by every value i starting at 2.
 *   We only need to check up to the square root, so the loop runs while
 *   i * i <= number. If any i divides evenly, it is not prime.
 *
 * Sample input / output:
 *   Input:  number = 29
 *   Output: 29 is a prime number.
 */
public class PrimeNumberFinder {

    public static void main(String[] args) {
        // The number we want to test.
        // (In a real program you could read this with a Scanner.)
        int number = 29;

        // We start by assuming the number IS prime, then try to prove it is not.
        boolean isPrime = true;

        // Numbers below 2 (like 0, 1, and negatives) are not prime by definition.
        if (number < 2) {
            isPrime = false;
        } else {
            // Trial division: test possible divisors from 2 upward.
            // Using i * i <= number means we only go up to the square root,
            // which is enough because any larger factor would already have a
            // matching smaller factor we tested earlier.
            for (int i = 2; i * i <= number; i++) {
                if (number % i == 0) {
                    // Found a divisor, so the number is not prime.
                    isPrime = false;
                    break;
                }
            }
        }

        // Print the conclusion based on what we found.
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }
    }
}
