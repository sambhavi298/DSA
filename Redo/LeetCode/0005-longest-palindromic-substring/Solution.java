/*
 * 5. Longest Palindromic Substring (Medium)
 *
 * Expand outward from every center, both odd and even length.
 *
 * Time O(n^2), space O(1).
 */
class Solution {
    private int start = 0, len = 0;
    public String longestPalindrome(String s) {
        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i);
            expand(s, i, i + 1);
        }
        return s.substring(start, start + len);
    }
    private void expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
        if (r - l - 1 > len) { len = r - l - 1; start = l + 1; }
    }
}
