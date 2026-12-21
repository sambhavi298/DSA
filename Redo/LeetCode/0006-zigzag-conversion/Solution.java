/*
 * 6. Zigzag Conversion (Medium)
 *
 * Append each character to its row, reversing direction at the top and bottom rows.
 *
 * Time O(n), space O(n).
 */
class Solution {
    public String convert(String s, int numRows) {
        if (numRows == 1) return s;
        StringBuilder[] rows = new StringBuilder[numRows];
        for (int i = 0; i < numRows; i++) rows[i] = new StringBuilder();
        int r = 0, d = 1;
        for (char c : s.toCharArray()) {
            rows[r].append(c);
            if (r == 0) d = 1;
            else if (r == numRows - 1) d = -1;
            r += d;
        }
        StringBuilder out = new StringBuilder();
        for (StringBuilder row : rows) out.append(row);
        return out.toString();
    }
}
