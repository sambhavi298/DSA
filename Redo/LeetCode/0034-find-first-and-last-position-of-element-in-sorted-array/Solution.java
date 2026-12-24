/*
 * 34. Find First and Last Position of Element in Sorted Array (Medium)
 *
 * Run a lower-bound binary search twice: the first index with value >= target gives the start; the first index with value >= target + 1 (minus one) gives the end. If the start doesn't hold the target, return `[-1, -1]`. Using `long` for target + 1 avoids overflow.
 *
 * Time O(log n), space O(1).
 */
class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = lowerBound(nums, target);
        if (first == nums.length || nums[first] != target) return new int[]{-1, -1};
        int last = lowerBound(nums, (long) target + 1) - 1;
        return new int[]{first, last};
    }

    // first index whose value is >= x
    private int lowerBound(int[] nums, long x) {
        int lo = 0, hi = nums.length;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (nums[mid] < x) lo = mid + 1;
            else hi = mid;
        }
        return lo;
    }
}
