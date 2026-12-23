import java.util.*;

/*
 * 30. Substring with Concatenation of All Words (Hard)
 *
 * All words share one length w, so scan with a sliding window in steps of w, once for each starting offset 0..w-1. Count words in the window; if a word is unknown, reset the window; if a word has too many copies, shrink from the left. When the window holds all m words, record its start.
 *
 * Time O(n * w) (each offset does O(n / w) steps, each costing O(w) for substring and hashing), space O(m * w).
 */
class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> res = new ArrayList<>();
        int n = s.length(), m = words.length, w = words[0].length();
        if (n < m * w) return res;
        Map<String, Integer> need = new HashMap<>();
        for (String word : words) need.merge(word, 1, Integer::sum);

        for (int offset = 0; offset < w; offset++) {      // each alignment mod w
            int left = offset, count = 0;
            Map<String, Integer> seen = new HashMap<>();
            for (int right = offset; right + w <= n; right += w) {
                String word = s.substring(right, right + w);
                if (!need.containsKey(word)) {
                    seen.clear(); count = 0; left = right + w;
                    continue;
                }
                seen.merge(word, 1, Integer::sum);
                count++;
                while (seen.get(word) > need.get(word)) {  // too many copies: shrink
                    String lw = s.substring(left, left + w);
                    seen.merge(lw, -1, Integer::sum);
                    count--;
                    left += w;
                }
                if (count == m) {
                    res.add(left);
                    String lw = s.substring(left, left + w);
                    seen.merge(lw, -1, Integer::sum);
                    count--;
                    left += w;
                }
            }
        }
        return res;
    }
}
