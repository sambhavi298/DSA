/*
 * 72. Edit Distance (Medium)
 *
 * `dp[i][j]` is the fewest edits to turn the first `i` characters of word1 into the first `j` of word2. If the last characters match, take `dp[i-1][j-1]`. Otherwise take 1 plus the best of replace (`dp[i-1][j-1]`), delete (`dp[i-1][j]`) and insert (`dp[i][j-1]`). Each row depends only on the previous row, so two rows are enough.
 *
 * Time O(n·m), space O(m).
 */
class Solution {
    public int minDistance(String word1, String word2) {
        int n = word1.length(), m = word2.length();
        int[] prev = new int[m + 1], cur = new int[m + 1];
        for (int j = 0; j <= m; j++) prev[j] = j;
        for (int i = 1; i <= n; i++) {
            cur[0] = i;
            for (int j = 1; j <= m; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    cur[j] = prev[j - 1];
                } else {
                    cur[j] = 1 + Math.min(prev[j - 1], Math.min(prev[j], cur[j - 1]));
                }
            }
            int[] t = prev; prev = cur; cur = t;
        }
        return prev[m];
    }
}
