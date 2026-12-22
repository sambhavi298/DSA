/*
 * 11. Container With Most Water (Medium)
 *
 * Start with pointers at both ends. The area is limited by the shorter wall, so move the shorter wall inward; moving the taller one can never help.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1, best = 0;
        while (l < r) {
            best = Math.max(best, Math.min(height[l], height[r]) * (r - l));
            if (height[l] < height[r]) l++;
            else r--;
        }
        return best;
    }
}
