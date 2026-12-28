/*
 * 76. Minimum Window Substring (Hard)
 *
 * Sliding window with a need-count per character. `need[c]` starts as the count of `c` in `t`, and `missing` is the number of required characters still unmatched. Expanding right decrements `need`. A character only reduces `missing` if its count was still positive. When `missing` hits 0, the window is valid: record it if it's the shortest so far, then shrink from the left until it becomes invalid again.
 *
 * Time O(|s| + |t|), space O(1) for a fixed 128-character alphabet.
 */
class Solution {
    public String minWindow(String s, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int missing = t.length();
        int bestStart = 0, bestLen = Integer.MAX_VALUE;
        int left = 0;
        for (int right = 0; right < s.length(); right++) {
            if (need[s.charAt(right)]-- > 0) missing--;
            while (missing == 0) {
                if (right - left + 1 < bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                if (++need[s.charAt(left)] > 0) missing++;
                left++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestStart, bestStart + bestLen);
    }
}
