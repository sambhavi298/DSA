/*
 * 53. Maximum Subarray (Medium)
 *
 * Kadane's algorithm. At each element, either extend the best subarray ending at the previous element or start fresh here, whichever is larger. The answer is the best value seen at any position.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int maxSubArray(int[] nums) {
        int best = nums[0], cur = nums[0];
        for (int i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }
}
