import java.util.*;

/*
 * 1. Two Sum (Easy)
 *
 * Remember each value's index in a map; for every number, look up the partner it needs.
 *
 * Time O(n), space O(n).
 */
class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) return new int[]{j, i};
            seen.put(nums[i], i);
        }
        return new int[0];
    }
}
