/*
 * 41. First Missing Positive (Hard)
 *
 * Use the array itself as a hash set: a value v in [1, n] belongs at index v-1. Swap each value into its home slot (repeating until the current value is out of range or already in place). Then the first index i where nums[i] != i+1 gives the answer i+1; if all slots are right, the answer is n+1. Each swap places one value permanently, so the work is linear.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] > 0 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                int j = nums[i] - 1;
                int t = nums[i]; nums[i] = nums[j]; nums[j] = t;
            }
        }
        for (int i = 0; i < n; i++) if (nums[i] != i + 1) return i + 1;
        return n + 1;
    }
}
