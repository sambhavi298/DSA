/*
 * 35. Search Insert Position (Easy)
 *
 * This is exactly a lower-bound search: find the first index whose value is >= target. That index is either the target's position or where it should be inserted.
 *
 * Time O(log n), space O(1).
 */
class Solution {
    public int searchInsert(int[] nums, int target) {
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < target) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
