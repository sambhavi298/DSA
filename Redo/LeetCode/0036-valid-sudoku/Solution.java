/*
 * 36. Valid Sudoku (Medium)
 *
 * Single pass over the 81 cells, tracking which digits have appeared in each row, column and 3x3 box with bitmasks. A repeated digit in any of the three means the board is invalid. Box index is `(r / 3) * 3 + c / 3`.
 *
 * Time O(81) = O(1), space O(1).
 */
class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] rows = new int[9], cols = new int[9], boxes = new int[9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char ch = board[r][c];
                if (ch == '.') continue;
                int bit = 1 << (ch - '1');
                int b = (r / 3) * 3 + c / 3;
                if ((rows[r] & bit) != 0 || (cols[c] & bit) != 0 || (boxes[b] & bit) != 0) return false;
                rows[r] |= bit;
                cols[c] |= bit;
                boxes[b] |= bit;
            }
        }
        return true;
    }
}
