/*
 * 7. Reverse Integer (Medium)
 *
 * Build the result digit by digit, checking for overflow before each multiply by 10.
 *
 * Time O(log x), space O(1).
 */
class Solution {
    public int reverse(int x) {
        int r = 0;
        while (x != 0) {
            int d = x % 10;
            x /= 10;
            if (r > Integer.MAX_VALUE / 10 || r < Integer.MIN_VALUE / 10) return 0;
            r = r * 10 + d;
        }
        return r;
    }
}
