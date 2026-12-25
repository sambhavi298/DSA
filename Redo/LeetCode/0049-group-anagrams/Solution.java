import java.util.*;

/*
 * 49. Group Anagrams (Medium)
 *
 * Anagrams share the same sorted-letter string, so use that as a hash map key and collect the original words under it.
 *
 * Time O(N * K log K) for N strings of max length K, space O(N * K).
 */
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] c = s.toCharArray();
            Arrays.sort(c);
            map.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
