import java.util.*;

/*
 * 51. N-Queens (Hard)
 *
 * Place one queen per row, trying each column. Three boolean arrays record which columns and which two diagonals (r+c and r-c) are taken, so a placement check is O(1). When all rows are filled, build the board from the recorded columns; undo the marks when backtracking.
 *
 * Time O(n!) in the worst case (heavily pruned), space O(n) beyond the output.
 */
class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        int[] queenCol = new int[n];
        boolean[] cols = new boolean[n], d1 = new boolean[2 * n], d2 = new boolean[2 * n];
        place(0, n, queenCol, cols, d1, d2, res);
        return res;
    }
    private void place(int r, int n, int[] q, boolean[] cols, boolean[] d1, boolean[] d2, List<List<String>> res) {
        if (r == n) {
            List<String> board = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                char[] row = new char[n];
                Arrays.fill(row, '.');
                row[q[i]] = 'Q';
                board.add(new String(row));
            }
            res.add(board);
            return;
        }
        for (int c = 0; c < n; c++) {
            if (cols[c] || d1[r + c] || d2[r - c + n]) continue;
            cols[c] = d1[r + c] = d2[r - c + n] = true;
            q[r] = c;
            place(r + 1, n, q, cols, d1, d2, res);
            cols[c] = d1[r + c] = d2[r - c + n] = false;
        }
    }
}
