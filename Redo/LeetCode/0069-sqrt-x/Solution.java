/*
 * 69. Sqrt(x) (Easy)
 *
 * Binary search for the largest integer whose square does not exceed x. Squares are computed in long to avoid overflow near Integer.MAX_VALUE.
 *
 * Time O(log x), space O(1).
 */
class Solution {
    public int mySqrt(int x) {
        long lo = 0, hi = x;
        while (lo < hi) {
            long mid = (lo + hi + 1) / 2;
            if (mid * mid <= x) lo = mid;
            else hi = mid - 1;
        }
        return (int) lo;
    }
}
