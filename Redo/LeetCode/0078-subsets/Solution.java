import java.util.*;

/*
 * 78. Subsets (Medium)
 *
 * Start with just the empty set. For each number, copy every subset built so far and add the number to the copy. The collection doubles each time, so after all numbers you hold all 2^n subsets.
 *
 * Time O(n · 2^n), space O(n · 2^n) for the output.
 */
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        res.add(new ArrayList<>());
        for (int x : nums) {
            int size = res.size();
            for (int i = 0; i < size; i++) {
                List<Integer> next = new ArrayList<>(res.get(i));
                next.add(x);
                res.add(next);
            }
        }
        return res;
    }
}
