/*
 * 87. Scramble String (Hard)
 *
 * A string is a scramble of another if you can split it in two, optionally swap the halves, and recursively scramble each half. Define `dp[len][i][j]` as true when `s1[i..i+len)` is a scramble of `s2[j..j+len)`. Length 1 is just a character match. For longer lengths, try every split point `k`. Either the pieces line up without a swap, so `s1`'s first `k` characters match `s2`'s first `k` and the rests match. Or they cross over with a swap, so `s1`'s first `k` match `s2`'s last `k` and the rests match. Build up from short lengths to the full string.
 *
 * Time O(n^4), space O(n^3). Both are fine for n ≤ 30.
 */
class Solution {
    public boolean isScramble(String s1, String s2) {
        int n = s1.length();
        if (n != s2.length()) return false;
        boolean[][][] dp = new boolean[n + 1][n][n];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                dp[1][i][j] = s1.charAt(i) == s2.charAt(j);
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                for (int j = 0; j + len <= n; j++) {
                    for (int k = 1; k < len; k++) {
                        boolean noSwap = dp[k][i][j] && dp[len - k][i + k][j + k];
                        boolean swap = dp[k][i][j + len - k] && dp[len - k][i + k][j];
                        if (noSwap || swap) { dp[len][i][j] = true; break; }
                    }
                }
            }
        }
        return dp[n][0][0];
    }
}
