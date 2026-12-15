/*
 * 1523. Count Odd Numbers in an Interval Range
 *
 * Approach 1: Loop + Modulo
 *  - Check every number and count those with a non-zero remainder mod 2.
 *  - Time: O(high - low + 1), Space: O(1)
 *
 * Approach 2: Mathematical formula (recommended)
 *  - Odd numbers from 0 to x: f(x) = floor((x + 1) / 2)
 *  - Subtract the odd integers before low from those up to high:
 *    (high + 1) / 2 - low / 2
 *  - Time: O(1), Space: O(1)
 *
 * Key points
 *  - n % 2 != 0 -> odd, n % 2 == 0 -> even.
 *  - (x + 1) / 2 counts odd numbers from 0 to x (integer division).
 *  - Look for mathematical patterns when counting numbers in a range;
 *    you may get O(1) instead of O(n).
 */
class Solution {

    // Approach 1: Loop + Modulo
    public int countOddsLoop(int low, int high) {
        int count = 0;

        for (int i = low; i <= high; i++) {
            if (i % 2 != 0) {
                count++;
            }
        }

        return count;
    }

    // Approach 2: Mathematical formula (submit this one on LeetCode)
    public int countOdds(int low, int high) {
        return (high + 1) / 2 - low / 2;
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        int[][] tests = {{3, 7}, {8, 10}, {0, 0}, {1, 1}, {0, 1000}};

        for (int[] t : tests) {
            System.out.println(t[0] + ", " + t[1] + " -> loop: "
                    + s.countOddsLoop(t[0], t[1])
                    + ", formula: " + s.countOdds(t[0], t[1]));
        }
    }
}
