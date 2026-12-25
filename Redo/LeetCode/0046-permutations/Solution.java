import java.util.*;

/*
 * 46. Permutations (Medium)
 *
 * Backtracking by swapping. At depth k, swap each later element into position k, recurse on k+1, then swap back. Every leaf is a distinct arrangement because the elements are distinct.
 *
 * Time O(n * n!), space O(n) recursion depth (excluding output).
 */
class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, 0, res);
        return res;
    }
    private void backtrack(int[] a, int k, List<List<Integer>> res) {
        if (k == a.length) {
            List<Integer> p = new ArrayList<>();
            for (int x : a) p.add(x);
            res.add(p);
            return;
        }
        for (int i = k; i < a.length; i++) {
            swap(a, k, i);
            backtrack(a, k + 1, res);
            swap(a, k, i);
        }
    }
    private void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
}
