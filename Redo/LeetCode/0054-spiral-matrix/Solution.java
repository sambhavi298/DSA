import java.util.*;

/*
 * 54. Spiral Matrix (Medium)
 *
 * Peel the matrix layer by layer using four shrinking boundaries (top, bottom, left, right). Walk right, down, left, up, shrinking a boundary after each side. The extra boundary checks before the left and up passes stop a single remaining row or column from being traversed twice.
 *
 * Time O(m*n), space O(1) beyond the output.
 */
class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) res.add(matrix[top][j]);
            top++;
            for (int i = top; i <= bottom; i++) res.add(matrix[i][right]);
            right--;
            if (top <= bottom) {
                for (int j = right; j >= left; j--) res.add(matrix[bottom][j]);
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) res.add(matrix[i][left]);
                left++;
            }
        }
        return res;
    }
}
