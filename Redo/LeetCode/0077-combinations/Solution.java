import java.util.*;

/*
 * 77. Combinations (Medium)
 *
 * Backtracking. Build each combination in increasing order, only picking numbers larger than the last one so no combination repeats in a different order. Prune: if there aren't enough numbers left to reach size `k`, stop the loop early.
 *
 * Time O(k · C(n,k)), space O(k) for recursion, excluding output.
 */
class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>(), res);
        return res;
    }
    private void backtrack(int start, int n, int k, List<Integer> cur, List<List<Integer>> res) {
        if (cur.size() == k) { res.add(new ArrayList<>(cur)); return; }
        for (int i = start; i <= n - (k - cur.size()) + 1; i++) {
            cur.add(i);
            backtrack(i + 1, n, k, cur, res);
            cur.remove(cur.size() - 1);
        }
    }
}
