/*
 * 44. Wildcard Matching (Hard)
 *
 * Greedy two-pointer matching with backtracking to only the most recent `*`. Advance on `?` or an equal character. On `*`, remember its position and the current string index. On a mismatch, if a star exists, retry with the star absorbing one more character. Trailing stars in the pattern are skipped at the end.
 *
 * Time O(m*n) worst case (typically near linear), space O(1).
 */
class Solution {
    public boolean isMatch(String s, String p) {
        int i = 0, j = 0, star = -1, mark = 0;
        while (i < s.length()) {
            if (j < p.length() && (p.charAt(j) == '?' || p.charAt(j) == s.charAt(i))) {
                i++; j++;
            } else if (j < p.length() && p.charAt(j) == '*') {
                star = j++; mark = i;
            } else if (star != -1) {
                j = star + 1; i = ++mark;
            } else return false;
        }
        while (j < p.length() && p.charAt(j) == '*') j++;
        return j == p.length();
    }
}
