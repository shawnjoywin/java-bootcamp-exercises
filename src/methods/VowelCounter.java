package methods;

/**
 * Exercise 14: VowelCounter
 *
 * Problem:
 *   Count how many vowels (a, e, i, o, u) appear in a piece of text.
 *   The count should be case-insensitive, so 'A' and 'a' both count.
 *
 * Approach:
 *   Write a helper method countVowels that loops over every character.
 *   Lowercase each character first so we only have to check 5 letters.
 *   For each character, check if it matches one of the vowels and add to a counter.
 *
 * Sample input / output:
 *   Input:  "Hello World, Java is fun!"
 *   Output: The text is: Hello World, Java is fun!
 *           Number of vowels: 7
 */
public class VowelCounter {

    public static void main(String[] args) {
        // Hardcoded sample sentence so the program runs without input.
        // (In a real program you could read this with a Scanner.)
        String text = "Hello World, Java is fun!";

        int count = countVowels(text);

        System.out.println("The text is: " + text);
        System.out.println("Number of vowels: " + count);
    }

    // Counts the vowels in the given text (case-insensitive).
    public static int countVowels(String text) {
        // Guard against a null string so we don't crash.
        if (text == null) {
            return 0;
        }

        int count = 0;

        // Look at each character one at a time.
        for (int i = 0; i < text.length(); i++) {
            // Lowercase the character so 'A' and 'a' are treated the same.
            char letter = Character.toLowerCase(text.charAt(i));

            if (letter == 'a' || letter == 'e' || letter == 'i'
                    || letter == 'o' || letter == 'u') {
                count++;
            }
        }

        return count;
    }
}
