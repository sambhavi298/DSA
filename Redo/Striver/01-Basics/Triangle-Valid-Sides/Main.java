/*
 * Check Whether a Triangle is Valid Using Three Sides
 * Triangle Inequality Theorem: the sum of any two sides must be strictly
 * greater than the third side.
 *      a + b > c,  a + c > b,  b + c > a
 *
 * Approach 1: single boolean expression
 * Approach 2: return false when any "invalid" condition holds
 *
 * Important
 *  - Use > and not >=. If two sides add up to the third, the points lie on a
 *    straight line and do not form a triangle.
 *  - For unrestricted integer inputs, use long for the additions to avoid
 *    integer overflow.
 *
 * Time: O(1), Space: O(1)
 */
public class Main {

    // Approach 1
    static boolean isValid(int a, int b, int c) {
        return a + b > c &&
               a + c > b &&
               b + c > a;
    }

    // Approach 2
    static boolean isValidAlt(int a, int b, int c) {
        if (a + b <= c || a + c <= b || b + c <= a)
            return false;

        return true;
    }

    public static void main(String[] args) {
        int[][] tests = {{3, 4, 5}, {1, 2, 3}, {1, 1, 5}, {5, 5, 5}};

        for (int[] t : tests) {
            System.out.println(t[0] + ", " + t[1] + ", " + t[2]
                    + " -> " + isValid(t[0], t[1], t[2])
                    + " | " + isValidAlt(t[0], t[1], t[2]));
        }
    }
}
