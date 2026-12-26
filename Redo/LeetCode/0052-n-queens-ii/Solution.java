/*
 * 52. N-Queens II (Hard)
 *
 * Same search as N-Queens, but only count solutions. Column and diagonal occupancy is stored in bitmasks passed down the recursion, so nothing needs undoing.
 *
 * Time O(n!) worst case (pruned), space O(n) recursion depth.
 */
class Solution {
    public int totalNQueens(int n) {
        return count(0, n, 0, 0, 0);
    }
    private int count(int r, int n, int cols, int d1, int d2) {
        if (r == n) return 1;
        int total = 0;
        for (int c = 0; c < n; c++) {
            int a = 1 << c, b = 1 << (r + c), d = 1 << (r - c + n);
            if ((cols & a) != 0 || (d1 & b) != 0 || (d2 & d) != 0) continue;
            total += count(r + 1, n, cols | a, d1 | b, d2 | d);
        }
        return total;
    }
}
