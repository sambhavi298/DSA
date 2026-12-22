/*
 * 14. Longest Common Prefix (Easy)
 *
 * Take the first string as the candidate prefix and shorten it until every other string starts with it.
 *
 * Time O(S) where S is the total number of characters, space O(1) beyond the result.
 */
class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (int i = 1; i < strs.length && !prefix.isEmpty(); i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
            }
        }
        return prefix;
    }
}
