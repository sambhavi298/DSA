/*
 * 63. Unique Paths II (Medium)
 *
 * Same recurrence as Unique Paths, but a cell with an obstacle has zero ways. Seed the starting cell with 1 (it becomes 0 if the start itself is blocked), zero out obstacle cells, and otherwise add the left neighbour to the value carried down from above.
 *
 * Time O(m*n), space O(n).
 */
class Solution {
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int n = obstacleGrid[0].length;
        int[] dp = new int[n];
        dp[0] = 1;
        for (int[] row : obstacleGrid) {
            for (int j = 0; j < n; j++) {
                if (row[j] == 1) dp[j] = 0;
                else if (j > 0) dp[j] += dp[j - 1];
            }
        }
        return dp[n - 1];
    }
}
