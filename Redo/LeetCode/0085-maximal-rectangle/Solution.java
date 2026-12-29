/*
 * 85. Maximal Rectangle (Hard)
 *
 * Reduce it to problem 84. Go row by row and keep, for each column, the number of consecutive `1`s ending at the current row. That array is a histogram. A rectangle of 1s that ends on this row is a rectangle in that histogram. Run the largest-rectangle routine on every row and keep the best result.
 *
 * Time O(rows · cols), space O(cols).
 */
class Solution {
    public int maximalRectangle(char[][] matrix) {
        if (matrix.length == 0) return 0;
        int n = matrix[0].length, best = 0;
        int[] h = new int[n];
        for (char[] row : matrix) {
            for (int j = 0; j < n; j++) h[j] = row[j] == '1' ? h[j] + 1 : 0;
            best = Math.max(best, largest(h));
        }
        return best;
    }

    private int largest(int[] heights) {
        int n = heights.length, best = 0;
        int[] stack = new int[n + 1];
        int top = -1;
        for (int i = 0; i <= n; i++) {
            int h = (i == n) ? 0 : heights[i];
            while (top >= 0 && heights[stack[top]] >= h) {
                int height = heights[stack[top--]];
                int left = (top < 0) ? -1 : stack[top];
                best = Math.max(best, height * (i - left - 1));
            }
            stack[++top] = i;
        }
        return best;
    }
}
