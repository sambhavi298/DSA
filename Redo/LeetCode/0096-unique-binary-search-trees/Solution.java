/*
 * 96. Unique Binary Search Trees (Medium)
 *
 * Only the number of nodes matters, not their values. With `i` nodes, choose which node `r` is the root. Then `r-1` nodes go left and `i-r` go right, and the two sides are independent, so multiply their counts. Summing over `r` gives `dp[i] = Σ dp[r-1] * dp[i-r]`, with `dp[0] = 1`. These are the Catalan numbers. For n ≤ 19 the answer fits in an `int`.
 *
 * Time O(n²), space O(n).
 */
class Solution {
    public int numTrees(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++) {
            for (int r = 1; r <= i; r++) {
                dp[i] += dp[r - 1] * dp[i - r];
            }
        }
        return dp[n];
    }
}
