/*
 * 70. Climbing Stairs (Easy)
 *
 * The last move onto step n was either a 1-step from n-1 or a 2-step from n-2, so ways(n) = ways(n-1) + ways(n-2), a Fibonacci sequence. Keep only the last two values.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int climbStairs(int n) {
        int prev = 1, cur = 1;
        for (int i = 2; i <= n; i++) {
            int next = prev + cur;
            prev = cur;
            cur = next;
        }
        return cur;
    }
}
