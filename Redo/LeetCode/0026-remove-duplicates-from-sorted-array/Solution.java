/*
 * 26. Remove Duplicates from Sorted Array (Easy)
 *
 * Since the array is sorted, duplicates are adjacent. Keep a write index; copy an element forward only when it differs from the last one written.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int removeDuplicates(int[] nums) {
        int w = 1;
        for (int r = 1; r < nums.length; r++) {
            if (nums[r] != nums[w - 1]) nums[w++] = nums[r];
        }
        return nums.length == 0 ? 0 : w;
    }
}
