/*
 * 79. Word Search (Medium)
 *
 * Try every cell as a starting point and run DFS in four directions, matching one letter at a time. To avoid reusing a cell on the same path, temporarily overwrite it with `#`, then restore it on the way back (backtracking). Return true as soon as the whole word is matched.
 *
 * Time O(m·n·3^L) where L is the word length (after the first step each move has at most 3 choices). Space O(L) for recursion.
 */
class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length, n = board[0].length;
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (dfs(board, word, 0, i, j)) return true;
        return false;
    }
    private boolean dfs(char[][] b, String w, int idx, int i, int j) {
        if (idx == w.length()) return true;
        if (i < 0 || j < 0 || i >= b.length || j >= b[0].length || b[i][j] != w.charAt(idx)) return false;
        char saved = b[i][j];
        b[i][j] = '#';
        boolean found = dfs(b, w, idx + 1, i + 1, j) || dfs(b, w, idx + 1, i - 1, j)
                || dfs(b, w, idx + 1, i, j + 1) || dfs(b, w, idx + 1, i, j - 1);
        b[i][j] = saved;
        return found;
    }
}
