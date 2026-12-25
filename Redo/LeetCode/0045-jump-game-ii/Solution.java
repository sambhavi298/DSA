/*
 * 45. Jump Game II (Medium)
 *
 * Greedy BFS by levels. Track the farthest index reachable with the current number of jumps (`curEnd`) and the farthest reachable with one more jump (`far`). When the scan reaches `curEnd`, a jump is needed: count it and extend the boundary to `far`. The loop stops before the last index.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int jump(int[] nums) {
        int jumps = 0, curEnd = 0, far = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            far = Math.max(far, i + nums[i]);
            if (i == curEnd) { jumps++; curEnd = far; }
        }
        return jumps;
    }
}
