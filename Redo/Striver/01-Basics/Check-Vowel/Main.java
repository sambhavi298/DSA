/*
 * Check Whether a Character is a Vowel
 * A character is a vowel if it is a, e, i, o, u (uppercase or lowercase).
 * Otherwise, it is a consonant. Input is assumed to be an English letter.
 *
 * Approach 1: Direct character comparison - compares against all 10 vowels.
 * Approach 2: Character.toLowerCase()     - lowercase first, then compare
 *                                           against 5 vowels (clean, readable).
 * Approach 3: Bitmasking (advanced)       - ch & 0x1F extracts the last 5 bits
 *                                           (same for upper and lower case);
 *                                           0x208222 has a 1 at the vowel
 *                                           positions 1, 5, 9, 15, 21.
 *                                           Clever, but less readable and
 *                                           unnecessary for ordinary tests.
 *
 * All approaches: Time O(1), Space O(1)
 *
 * Takeaway: prefer Character.toLowerCase() followed by direct comparison.
 */
public class Main {

    // Approach 1: Direct comparison
    static boolean isVowelDirect(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u' ||
               ch == 'A' || ch == 'E' || ch == 'I' ||
               ch == 'O' || ch == 'U';
    }

    // Approach 2: Character.toLowerCase()
    static boolean isVowelLower(char ch) {
        ch = Character.toLowerCase(ch);

        return ch == 'a' || ch == 'e' || ch == 'i' ||
               ch == 'o' || ch == 'u';
    }

    // Approach 3: Bitmasking
    static boolean isVowelBitmask(char ch) {
        return ((0x208222 >> (ch & 0x1F)) & 1) == 1;
    }

    public static void main(String[] args) {
        char[] tests = {'a', 'E', 'Z', 'b', 'u'};

        for (char ch : tests) {
            System.out.println(ch + " -> direct: " + isVowelDirect(ch)
                    + ", lower: " + isVowelLower(ch)
                    + ", bitmask: " + isVowelBitmask(ch));
        }
    }
}
