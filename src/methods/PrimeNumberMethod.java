package methods;

/**
 * Exercise 12: PrimeNumberMethod
 *
 * Problem:
 *   Decide whether a number is prime, and print every prime number from 1 to 20.
 *
 * Approach:
 *   Write a reusable method isPrime(int n) that uses trial division: numbers
 *   below 2 are not prime, otherwise we test divisors from 2 up to n/2. If any
 *   divides evenly, the number is not prime. In main we reuse this one method
 *   both to check a few single numbers and inside a loop for the range 1..20.
 *
 * Sample input / output:
 *   Input:  test numbers 7, 10, 1, 2, 23 and the range 1..20
 *   Output:
 *     Is 7 prime? true
 *     Is 10 prime? false
 *     Is 1 prime? false
 *     Is 2 prime? true
 *     Is 23 prime? true
 *     Prime numbers from 1 to 20:
 *     2 3 5 7 11 13 17 19
 */
public class PrimeNumberMethod {

    public static void main(String[] args) {
        // A few individual numbers to test. The point of this exercise is that
        // we only wrote the "is it prime" logic once, in isPrime(), and reuse it.
        // (In a real program you could read these with a Scanner.)
        int[] testNumbers = {7, 10, 1, 2, 23};

        for (int i = 0; i < testNumbers.length; i++) {
            int number = testNumbers[i];
            System.out.println("Is " + number + " prime? " + isPrime(number));
        }

        // Now reuse the same method in a loop to find all primes in a range.
        System.out.println("Prime numbers from 1 to 20:");
        for (int number = 1; number <= 20; number++) {
            if (isPrime(number)) {
                // print on the same line with a trailing space
                System.out.print(number + " ");
            }
        }
        System.out.println(); // move to a new line after the list
    }

    // Returns true if n is a prime number, false otherwise.
    // Trial division: a prime has no divisors other than 1 and itself.
    public static boolean isPrime(int n) {
        // 0, 1 and any negative number are not prime by definition.
        if (n < 2) {
            return false;
        }

        // Check possible divisors from 2 up to n/2. If we find one that
        // divides n evenly, then n is not prime.
        for (int divisor = 2; divisor <= n / 2; divisor++) {
            if (n % divisor == 0) {
                return false;
            }
        }

        // No divisor found, so n is prime.
        return true;
    }
}
