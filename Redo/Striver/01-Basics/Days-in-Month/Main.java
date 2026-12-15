/*
 * Find Number of Days in a Given Month
 *
 * Approach 1: if-else (recommended)
 * Approach 2: switch statement with grouped case labels
 *
 * Concepts
 *  - String.equals() compares string contents (never use == for strings).
 *  - || checks multiple conditions (OR).
 *  - Multiple case labels can share the same return statement.
 *
 * Time: O(1), Space: O(1)
 */
public class Main {

    // Approach 1: if-else
    static int getNumberOfDays(String month) {
        if (month.equals("february"))
            return 28;

        if (month.equals("april") || month.equals("june") ||
            month.equals("september") || month.equals("november"))
            return 30;

        return 31;
    }

    // Approach 2: switch
    static int getNumberOfDaysSwitch(String month) {
        switch (month) {
            case "february":
                return 28;

            case "april":
            case "june":
            case "september":
            case "november":
                return 30;

            case "january":
            case "march":
            case "may":
            case "july":
            case "august":
            case "october":
            case "december":
                return 31;

            default:
                return -1;
        }
    }

    public static void main(String[] args) {
        String[] tests = {"january", "february", "april", "december"};

        for (String m : tests) {
            System.out.println(m + " -> " + getNumberOfDays(m)
                    + " | " + getNumberOfDaysSwitch(m));
        }
    }
}
