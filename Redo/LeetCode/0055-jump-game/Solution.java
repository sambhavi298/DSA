/*
 * 55. Jump Game (Medium)
 *
 * Greedy: track the farthest index reachable so far. If the scan reaches an index beyond that frontier, the end is unreachable; otherwise keep extending the frontier with i + nums[i].
 *
 * Time O(n), space O(1).
 */
class Solution {
    public boolean canJump(int[] nums) {
        int far = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > far) return false;
            far = Math.max(far, i + nums[i]);
        }
        return true;
    }
}
