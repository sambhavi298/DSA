/*
 * 91. Decode Ways (Medium)
 *
 * Let `dp[i]` be the number of ways to decode the suffix starting at `i`. A `'0'` can't start a code, so `dp[i] = 0` there. Otherwise the digit alone is a valid letter, which gives `dp[i+1]` ways. If it can also pair with the next digit into 10-26 (first digit `1`, or first digit `2` and second `0`-`6`), add `dp[i+2]`. Only the last two values are needed, so keep two variables and walk from the right.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int next = 1, next2 = 0; // dp[i+1], dp[i+2]
        for (int i = n - 1; i >= 0; i--) {
            int cur = 0;
            char c = s.charAt(i);
            if (c != '0') {
                cur = next;
                if (i + 1 < n && (c == '1' || (c == '2' && s.charAt(i + 1) <= '6'))) {
                    cur += next2;
                }
            }
            next2 = next;
            next = cur;
        }
        return next;
    }
}
