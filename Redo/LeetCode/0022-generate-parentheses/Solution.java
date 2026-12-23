import java.util.*;

/*
 * 22. Generate Parentheses (Medium)
 *
 * Backtracking that only builds valid strings: you may add `(` while fewer than n are used, and `)` only while it wouldn't exceed the number of `(` so far.
 *
 * Time O(4^n / sqrt(n)) (Catalan number of results, each length 2n), space O(n) recursion depth (excluding output).
 */
class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        build(res, new StringBuilder(), 0, 0, n);
        return res;
    }

    private void build(List<String> res, StringBuilder sb, int open, int close, int n) {
        if (sb.length() == 2 * n) { res.add(sb.toString()); return; }
        if (open < n) {
            sb.append('(');
            build(res, sb, open + 1, close, n);
            sb.deleteCharAt(sb.length() - 1);
        }
        if (close < open) {
            sb.append(')');
            build(res, sb, open, close + 1, n);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
