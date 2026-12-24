import java.util.*;

/*
 * 39. Combination Sum (Medium)
 *
 * Backtracking where each element may be reused: at each step choose a candidate starting from index `start` (never earlier, so combinations aren't repeated in different orders), subtract it from the remaining target, and recurse with the same `start`. Sorting first lets us stop as soon as a candidate exceeds the remainder.
 *
 * Time O(N^(T/M)) in the worst case (N candidates, target T, smallest candidate M), space O(T/M) recursion depth.
 */
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        dfs(candidates, 0, target, new ArrayList<>(), res);
        return res;
    }

    private void dfs(int[] c, int start, int remain, List<Integer> path, List<List<Integer>> res) {
        if (remain == 0) { res.add(new ArrayList<>(path)); return; }
        for (int i = start; i < c.length && c[i] <= remain; i++) {
            path.add(c[i]);
            dfs(c, i, remain - c[i], path, res);      // same i: element can be reused
            path.remove(path.size() - 1);
        }
    }
}
