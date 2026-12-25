/*
 * 42. Trapping Rain Water (Hard)
 *
 * Water above a bar is limited by min(tallest bar to its left, tallest to its right) minus its height. Two pointers walk inward; whichever side currently has the lower bar is the limiting side, so its running max is a safe bound. Add max minus height for that bar and advance that pointer.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int trap(int[] height) {
        int l = 0, r = height.length - 1, lm = 0, rm = 0, water = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                lm = Math.max(lm, height[l]);
                water += lm - height[l++];
            } else {
                rm = Math.max(rm, height[r]);
                water += rm - height[r--];
            }
        }
        return water;
    }
}
