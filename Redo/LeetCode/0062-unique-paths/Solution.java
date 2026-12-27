import java.util.*;

/*
 * 62. Unique Paths (Medium)
 *
 * The number of ways to reach a cell is the ways from above plus the ways from the left. Only the previous row is needed, so keep one array initialised to 1 (first row) and add the left neighbour as you sweep each following row.
 *
 * Time O(m*n), space O(n).
 */
class Solution {
    public int uniquePaths(int m, int n) {
        int[] dp = new int[n];
        Arrays.fill(dp, 1);
        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
}
