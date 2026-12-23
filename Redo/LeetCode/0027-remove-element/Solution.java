/*
 * 27. Remove Element (Easy)
 *
 * One pass with a write index: copy every element that is not `val` to the front. The count of kept elements is the answer.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int removeElement(int[] nums, int val) {
        int w = 0;
        for (int x : nums) if (x != val) nums[w++] = x;
        return w;
    }
}
