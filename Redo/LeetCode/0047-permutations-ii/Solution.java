import java.util.*;

/*
 * 47. Permutations II (Medium)
 *
 * Sort so duplicates are adjacent, then build permutations with a `used` array. To avoid duplicate results, skip an element equal to its predecessor when the predecessor is not currently used (meaning it was already tried at this position).
 *
 * Time O(n * n!) worst case, space O(n) (excluding output).
 */
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        dfs(nums, new boolean[nums.length], new ArrayList<>(), res);
        return res;
    }
    private void dfs(int[] a, boolean[] used, List<Integer> path, List<List<Integer>> res) {
        if (path.size() == a.length) { res.add(new ArrayList<>(path)); return; }
        for (int i = 0; i < a.length; i++) {
            if (used[i]) continue;
            if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) continue;
            used[i] = true;
            path.add(a[i]);
            dfs(a, used, path, res);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
