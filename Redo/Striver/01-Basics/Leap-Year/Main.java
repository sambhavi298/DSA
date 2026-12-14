/*
 * Check if a Year is a Leap Year
 * A year is a leap year if:
 *  - it is divisible by 400, OR
 *  - it is divisible by 4 but NOT by 100.
 *
 * Approach 1: if-else (recommended)
 *  1. Divisible by 400 -> leap year.
 *  2. Divisible by 100 but not 400 -> not a leap year.
 *  3. Otherwise, divisible by 4 -> leap year.
 *  4. Otherwise -> not a leap year.
 *
 * Approach 2: single boolean expression (cleanest for coding tests)
 *
 * Time: O(1), Space: O(1)
 *
 * Takeaway: 400 -> leap, 100 -> not leap, 4 -> leap.
 */
public class Main {

    // Approach 1: if-else
    static boolean checkYearIfElse(int n) {
        if (n % 400 == 0)
            return true;

        if (n % 100 == 0)
            return false;

        return n % 4 == 0;
    }

    // Approach 2: single boolean expression
    static boolean checkYearExpression(int n) {
        return (n % 400 == 0) ||
               (n % 4 == 0 && n % 100 != 0);
    }

    public static void main(String[] args) {
        int[] years = {2000, 1900, 2024, 2021};

        for (int year : years) {
            System.out.println(year + " -> if-else: " + checkYearIfElse(year)
                    + ", expression: " + checkYearExpression(year));
        }
    }
}
