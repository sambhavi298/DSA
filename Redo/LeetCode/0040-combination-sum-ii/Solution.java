import java.util.*;

/*
 * 40. Combination Sum II (Medium)
 *
 * Same backtracking, but each element is used at most once, so recurse with `i + 1`. Candidates may contain duplicates, so after sorting, skip a value at a given depth if it equals the previous value at that same depth (`i > start && c[i] == c[i-1]`); that prevents duplicate combinations.
 *
 * Time O(2^n) worst case, space O(n) recursion depth.
 */
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        dfs(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int[] c, int start, int remain, List<Integer> path, List<List<Integer>> res) {
        if (remain == 0) { res.add(new ArrayList<>(path)); return; }
        for (int i = start; i < c.length && c[i] <= remain; i++) {
            if (i > start && c[i] == c[i - 1]) continue;   // skip duplicate at this depth
            path.add(c[i]);
            dfs(c, i + 1, remain - c[i], path, res);
            path.remove(path.size() - 1);
        }
    }
}
