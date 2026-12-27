/*
 * 64. Minimum Path Sum (Medium)
 *
 * The cheapest path into a cell comes through either the cell above or the cell to the left, so its cost is its own value plus the smaller of those two. A single rolling row is enough; the first row and first column have only one possible predecessor.
 *
 * Time O(m*n), space O(n).
 */
class Solution {
    public int minPathSum(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[] dp = new int[n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) dp[0] = grid[0][0];
                else if (i == 0) dp[j] = dp[j - 1] + grid[i][j];
                else if (j == 0) dp[0] += grid[i][0];
                else dp[j] = Math.min(dp[j], dp[j - 1]) + grid[i][j];
            }
        }
        return dp[n - 1];
    }
}
