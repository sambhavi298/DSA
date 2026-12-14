/*
 * Day of Week Using Switch
 * Map an integer (1-7) to its corresponding weekday.
 *
 * Approach 1: Traditional switch statement
 * Approach 2: Modern switch expression (Java 14+)
 *
 * Notes
 *  - case defines a matching value.
 *  - break prevents fall-through in a traditional switch (not needed when
 *    using return).
 *  - default handles unmatched values.
 *  - -> is the modern switch-expression syntax.
 *
 * Time: O(1), Space: O(1)
 *
 * Takeaway: know both if-else and switch. Use Character methods for character
 * classification and switch for mapping fixed values to outputs.
 */
public class Main {

    // Approach 1: Traditional switch
    static String getDayTraditional(int n) {
        switch (n) {
            case 1: return "Monday";
            case 2: return "Tuesday";
            case 3: return "Wednesday";
            case 4: return "Thursday";
            case 5: return "Friday";
            case 6: return "Saturday";
            case 7: return "Sunday";
            default: return "Invalid";
        }
    }

    // Approach 2: Switch expression (Java 14+)
    static String getDayModern(int n) {
        return switch (n) {
            case 1 -> "Monday";
            case 2 -> "Tuesday";
            case 3 -> "Wednesday";
            case 4 -> "Thursday";
            case 5 -> "Friday";
            case 6 -> "Saturday";
            case 7 -> "Sunday";
            default -> "Invalid";
        };
    }

    public static void main(String[] args) {
        int[] tests = {1, 5, 7, 8};

        for (int n : tests) {
            System.out.println(n + " -> " + getDayTraditional(n)
                    + " | " + getDayModern(n));
        }
    }
}
