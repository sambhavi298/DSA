/*
 * 74. Search a 2D Matrix (Medium)
 *
 * Rows are sorted and each row starts above where the previous one ended. So the matrix read row by row is one sorted array of `m*n` items. Binary search over indices `0..m*n-1`, mapping index `mid` to row `mid / n` and column `mid % n`.
 *
 * Time O(log(m·n)), space O(1).
 */
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int lo = 0, hi = m * n - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int v = matrix[mid / n][mid % n];
            if (v == target) return true;
            if (v < target) lo = mid + 1; else hi = mid - 1;
        }
        return false;
    }
}
