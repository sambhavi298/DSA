/*
 * 37. Sudoku Solver (Hard)
 *
 * Backtracking with bitmasks for used digits per row, column and box. At each step pick the empty cell with the fewest candidates (a cheap heuristic that prunes heavily), try each candidate, recurse, and undo on failure.
 *
 * Time: exponential in the worst case, but fast in practice thanks to the fewest-candidates heuristic; space O(1) for the fixed 9x9 board (recursion depth at most 81).
 */
class Solution {
    private int[] rows = new int[9], cols = new int[9], boxes = new int[9];
    private char[][] board;

    public void solveSudoku(char[][] board) {
        this.board = board;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') place(r, c, board[r][c] - '1', true);
            }
        }
        solve();
    }

    private void place(int r, int c, int d, boolean on) {
        int bit = 1 << d, b = (r / 3) * 3 + c / 3;
        if (on) { rows[r] |= bit; cols[c] |= bit; boxes[b] |= bit; }
        else { rows[r] &= ~bit; cols[c] &= ~bit; boxes[b] &= ~bit; }
    }

    private boolean solve() {
        int bestR = -1, bestC = -1, bestMask = 0, bestCount = 10;
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') continue;
                int mask = ~(rows[r] | cols[c] | boxes[(r / 3) * 3 + c / 3]) & 0x1FF;
                int cnt = Integer.bitCount(mask);
                if (cnt < bestCount) {
                    bestCount = cnt; bestR = r; bestC = c; bestMask = mask;
                    if (cnt <= 1) break;
                }
            }
            if (bestCount <= 1) break;
        }
        if (bestR == -1) return true;          // no empty cell left: solved
        if (bestCount == 0) return false;      // dead end
        for (int d = 0; d < 9; d++) {
            if ((bestMask & (1 << d)) == 0) continue;
            board[bestR][bestC] = (char) ('1' + d);
            place(bestR, bestC, d, true);
            if (solve()) return true;
            place(bestR, bestC, d, false);
            board[bestR][bestC] = '.';
        }
        return false;
    }
}
