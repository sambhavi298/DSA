/*
 * 31. Next Permutation (Medium)
 *
 * Scan from the right for the first position `i` where `nums[i] < nums[i+1]` (the end of the descending suffix is already the largest arrangement). Swap `nums[i]` with the smallest suffix element that is larger than it, then reverse the suffix so it becomes ascending (smallest). If no such `i` exists, the whole array is descending, and reversing it gives the first permutation.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length, i = n - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) i--;
        if (i >= 0) {
            int j = n - 1;
            while (nums[j] <= nums[i]) j--;
            swap(nums, i, j);
        }
        for (int l = i + 1, r = n - 1; l < r; l++, r--) swap(nums, l, r);
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i]; a[i] = a[j]; a[j] = t;
    }
}
