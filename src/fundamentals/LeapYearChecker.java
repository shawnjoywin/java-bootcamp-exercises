package fundamentals;

/**
 * Exercise 6: LeapYearChecker
 *
 * Problem:
 *   Check whether a given year is a leap year and print the conclusion.
 *
 * Approach:
 *   A year is a leap year when it is divisible by 4 AND
 *   (it is NOT divisible by 100 OR it is divisible by 400).
 *   We store the year in a variable and test that single condition with if/else.
 *
 * Sample input / output:
 *   Input:  year = 2024
 *   Output: 2024 is a leap year.
 */
public class LeapYearChecker {

    public static void main(String[] args) {
        // The year we want to check.
        // (In a real program you could read this with a Scanner.)
        int year = 2024;

        // The leap year rule:
        //   - divisible by 4   -> usually a leap year
        //   - BUT divisible by 100 -> not a leap year (e.g. 1900 is NOT a leap year)
        //   - UNLESS also divisible by 400 -> still a leap year (e.g. 2000 IS a leap year)
        boolean isLeapYear = (year % 4 == 0) && (year % 100 != 0 || year % 400 == 0);

        if (isLeapYear) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}
