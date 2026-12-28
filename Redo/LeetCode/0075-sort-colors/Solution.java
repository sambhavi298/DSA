/*
 * 75. Sort Colors (Medium)
 *
 * Dutch national flag. Keep three zones: 0s before `lo`, 2s after `hi`, and an unknown middle starting at `i`. A 0 swaps to the front and both `lo` and `i` advance. A 2 swaps to the back and only `hi` shrinks, because the swapped-in value is unchecked. A 1 just advances `i`.
 *
 * Time O(n), space O(1), one pass.
 */
class Solution {
    public void sortColors(int[] nums) {
        int lo = 0, i = 0, hi = nums.length - 1;
        while (i <= hi) {
            if (nums[i] == 0) {
                int t = nums[lo]; nums[lo] = nums[i]; nums[i] = t;
                lo++; i++;
            } else if (nums[i] == 2) {
                int t = nums[hi]; nums[hi] = nums[i]; nums[i] = t;
                hi--;
            } else {
                i++;
            }
        }
    }
}
