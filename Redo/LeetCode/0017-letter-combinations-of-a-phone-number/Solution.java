import java.util.*;

/*
 * 17. Letter Combinations of a Phone Number (Medium)
 *
 * Backtracking: for each digit in order, try each of its letters, recurse to the next digit, and record the string when all digits are used.
 *
 * Time O(4^n * n), space O(n) recursion depth (excluding output).
 */
class Solution {
    private static final String[] MAP =
        {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (digits.isEmpty()) return res;
        build(digits, 0, new StringBuilder(), res);
        return res;
    }

    private void build(String d, int i, StringBuilder cur, List<String> res) {
        if (i == d.length()) {
            res.add(cur.toString());
            return;
        }
        for (char c : MAP[d.charAt(i) - '0'].toCharArray()) {
            cur.append(c);
            build(d, i + 1, cur, res);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
