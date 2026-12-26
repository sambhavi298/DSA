/*
 * 59. Spiral Matrix II (Medium)
 *
 * Fill an n x n grid with 1..n^2 using the same four-boundary spiral walk as Spiral Matrix, writing an increasing counter instead of reading values. The guard conditions on the bottom and left passes handle the odd-n middle cell.
 *
 * Time O(n^2), space O(1) beyond the output.
 */
class Solution {
    public int[][] generateMatrix(int n) {
        int[][] m = new int[n][n];
        int top = 0, bottom = n - 1, left = 0, right = n - 1, k = 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) m[top][j] = k++;
            top++;
            for (int i = top; i <= bottom; i++) m[i][right] = k++;
            right--;
            for (int j = right; j >= left && top <= bottom; j--) m[bottom][j] = k++;
            bottom--;
            for (int i = bottom; i >= top && left <= right; i--) m[i][left] = k++;
            left++;
        }
        return m;
    }
}
