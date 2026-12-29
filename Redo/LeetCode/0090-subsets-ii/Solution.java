import java.util.*;

/*
 * 90. Subsets II (Medium)
 *
 * Same doubling idea as Subsets (problem 78), with a guard for repeats. Sort first so equal values are adjacent. Normally each number is added to every existing subset. If the number equals the previous one, add it only to the subsets created in the previous round (those from index `start` onward). Adding it to older subsets would recreate subsets already produced.
 *
 * Time O(n · 2^n), space O(n · 2^n) for the output.
 */
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        int start = 0;
        for (int i = 0; i < nums.length; i++) {
            int from = (i > 0 && nums[i] == nums[i - 1]) ? start : 0;
            int size = res.size();
            for (int j = from; j < size; j++) {
                List<Integer> next = new ArrayList<>(res.get(j));
                next.add(nums[i]);
                res.add(next);
            }
            start = size;
        }
        return res;
    }
}
