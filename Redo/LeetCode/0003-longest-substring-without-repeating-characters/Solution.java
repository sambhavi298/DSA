/*
 * 3. Longest Substring Without Repeating Characters (Medium)
 *
 * Sliding window; jump the left edge past the previous copy of the current character.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] next = new int[128];
        int best = 0, left = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            left = Math.max(left, next[c]);
            best = Math.max(best, i - left + 1);
            next[c] = i + 1;
        }
        return best;
    }
}
