/*
 * Check Character Type: Letter, Digit or Special Character
 *
 * Approach 1: Built-in Character methods (Character.isLetter, Character.isDigit)
 * Approach 2: ASCII range checks - useful when the problem restricts input to
 *             English letters and digits.
 *
 * Time: O(1), Space: O(1)
 */
public class Main {

    // Approach 1: Character methods
    static String checkTypeBuiltIn(char ch) {
        if (Character.isLetter(ch))
            return "Letter";
        else if (Character.isDigit(ch))
            return "Digit";
        else
            return "Special Character";
    }

    // Approach 2: ASCII ranges
    static String checkTypeAscii(char ch) {
        if ((ch >= 'A' && ch <= 'Z') ||
            (ch >= 'a' && ch <= 'z'))
            return "Letter";
        else if (ch >= '0' && ch <= '9')
            return "Digit";
        else
            return "Special Character";
    }

    public static void main(String[] args) {
        char[] tests = {'A', '7', '@', 'z'};

        for (char ch : tests) {
            System.out.println(ch + " -> " + checkTypeBuiltIn(ch)
                    + " | " + checkTypeAscii(ch));
        }
    }
}
