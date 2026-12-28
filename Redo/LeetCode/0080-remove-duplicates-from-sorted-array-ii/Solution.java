/*
 * 80. Remove Duplicates from Sorted Array II (Medium)
 *
 * Two pointers. `w` is where the next kept value goes. Keep a value if fewer than 2 values have been kept so far, or if it differs from `nums[w-2]`. In a sorted array, that means at most two copies of each value survive.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int removeDuplicates(int[] nums) {
        int w = 0;
        for (int x : nums) {
            if (w < 2 || x != nums[w - 2]) nums[w++] = x;
        }
        return w;
    }
}
