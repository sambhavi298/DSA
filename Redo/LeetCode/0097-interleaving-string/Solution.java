/*
 * 97. Interleaving String (Medium)
 *
 * Let `dp[i][j]` be true if the first `i` characters of `s1` and the first `j` of `s2` can interleave into the first `i+j` characters of `s3`. The last character of that prefix of `s3` came from either `s1` or `s2`. So `dp[i][j]` is true when `s1[i-1]` matches it and `dp[i-1][j]` is true, or `s2[j-1]` matches it and `dp[i][j-1]` is true. Only the previous row is needed, so one array is reused. If the lengths don't add up, the answer is false right away.
 *
 * Time O(m · n), space O(n).
 */
class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length(), n = s2.length();
        if (m + n != s3.length()) return false;
        boolean[] dp = new boolean[n + 1];
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 && j == 0) {
                    dp[j] = true;
                    continue;
                }
                char c = s3.charAt(i + j - 1);
                boolean ok = false;
                if (i > 0 && s1.charAt(i - 1) == c) ok = dp[j];       // dp[i-1][j]
                if (!ok && j > 0 && s2.charAt(j - 1) == c) ok = dp[j - 1]; // dp[i][j-1]
                dp[j] = ok;
            }
        }
        return dp[n];
    }
}
