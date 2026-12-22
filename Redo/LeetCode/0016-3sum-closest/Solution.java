import java.util.*;

/*
 * 16. 3Sum Closest (Medium)
 *
 * Same sort-and-two-pointers shape as 3Sum, but track the sum nearest the target and move the pointers according to whether the current sum is below or above it. An exact hit returns immediately.
 *
 * Time O(n^2), space O(1) (ignoring sort).
 */
class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int best = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length - 2; i++) {
            int l = i + 1, r = nums.length - 1;
            while (l < r) {
                int s = nums[i] + nums[l] + nums[r];
                if (Math.abs(s - target) < Math.abs(best - target)) best = s;
                if (s == target) return s;
                if (s < target) l++;
                else r--;
            }
        }
        return best;
    }
}
