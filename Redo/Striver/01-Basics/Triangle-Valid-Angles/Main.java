/*
 * Check Whether a Triangle is Valid Using Three Angles
 * Condition: A + B + C = 180 degrees, and each angle must be positive.
 *
 * Important
 *  - The sum must be exactly 180.
 *  - Zero or negative angles are invalid.
 *
 * Time: O(1), Space: O(1)
 */
public class Main {

    static boolean isValid(int a, int b, int c) {
        return a + b + c == 180 &&
               a > 0 && b > 0 && c > 0;
    }

    public static void main(String[] args) {
        int[][] tests = {{60, 60, 60}, {90, 90, 0}, {100, 50, 30}, {-10, 100, 90}};

        for (int[] t : tests) {
            System.out.println(t[0] + ", " + t[1] + ", " + t[2]
                    + " -> " + isValid(t[0], t[1], t[2]));
        }
    }
}
