/*
 * 48. Rotate Image (Medium)
 *
 * A 90-degree clockwise rotation equals a transpose (swap across the main diagonal) followed by reversing each row. Both steps are in place.
 *
 * Time O(n^2), space O(1).
 */
class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++) {
                int t = matrix[i][j]; matrix[i][j] = matrix[j][i]; matrix[j][i] = t;
            }
        for (int[] row : matrix)
            for (int l = 0, r = n - 1; l < r; l++, r--) {
                int t = row[l]; row[l] = row[r]; row[r] = t;
            }
    }
}
