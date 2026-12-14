/*
 * Check Whether a Number is Positive, Negative or Zero
 * Problem: Given an integer n, determine whether it is positive, negative or zero.
 *
 * Approach 1: If-Else (recommended, most readable)
 * Approach 2: Math.signum()      - returns 1.0, -1.0 or 0.0
 * Approach 3: Math.abs()         - CAUTION: Math.abs(Integer.MIN_VALUE) overflows
 *                                  and stays negative, so it is not reliable
 *                                  for the entire int range.
 * Approach 4: Ternary operator   - concise version of if-else
 * Approach 5: Integer.compare()  - returns 1, -1 or 0
 *
 * All approaches: Time O(1), Space O(1)
 *
 * Takeaways
 *  1. Zero is neither positive nor negative.
 *  2. Avoid Math.abs() for sign checking when boundary values are possible.
 *  3. Math.signum() works with floating-point values too (NaN needs care).
 *  4. For LeetCode and coding assessments, master Approach 1 and Approach 4.
 */
public class Main {

    // Approach 1: If-Else
    static String checkIfElse(int n) {
        if (n > 0) {
            return "Positive";
        } else if (n < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    // Approach 2: Math.signum()
    static String checkSignum(int n) {
        double sign = Math.signum(n);

        if (sign == 1.0) {
            return "Positive";
        } else if (sign == -1.0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    // Approach 3: Math.abs() (not reliable for Integer.MIN_VALUE)
    static String checkAbs(int n) {
        if (n == 0) {
            return "Zero";
        } else if (Math.abs(n) == n) {
            return "Positive";
        } else {
            return "Negative";
        }
    }

    // Approach 4: Ternary operator
    static String checkTernary(int n) {
        return n > 0 ? "Positive" :
               n < 0 ? "Negative" : "Zero";
    }

    // Approach 5: Integer.compare()
    static String checkCompare(int n) {
        int result = Integer.compare(n, 0);

        if (result > 0) {
            return "Positive";
        } else if (result < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    public static void main(String[] args) {
        int[] tests = {10, -15, 0, 100, -1};

        for (int n : tests) {
            System.out.println(n + " -> " + checkIfElse(n)
                    + " | " + checkSignum(n)
                    + " | " + checkAbs(n)
                    + " | " + checkTernary(n)
                    + " | " + checkCompare(n));
        }
    }
}
