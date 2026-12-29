/*
 * 81. Search in Rotated Sorted Array II (Medium)
 *
 * Binary search on a rotated array. At each step one half, left or right of `mid`, is properly sorted. Check whether the target lies inside the sorted half and discard the other half. Duplicates break this when `nums[lo] == nums[mid] == nums[hi]`, because you can't tell which half is sorted. In that case shrink both ends by one.
 *
 * Time O(log n) on average, O(n) worst case (for example, all equal values). Space O(1).
 */
class Solution {
    public boolean search(int[] nums, int target) {
        int lo = 0, hi = nums.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] == target) return true;
            if (nums[lo] == nums[mid] && nums[mid] == nums[hi]) {
                lo++; hi--;
            } else if (nums[lo] <= nums[mid]) {
                if (nums[lo] <= target && target < nums[mid]) hi = mid - 1;
                else lo = mid + 1;
            } else {
                if (nums[mid] < target && target <= nums[hi]) lo = mid + 1;
                else hi = mid - 1;
            }
        }
        return false;
    }
}
