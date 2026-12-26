/*
 * 58. Length of Last Word (Easy)
 *
 * Scan from the end: skip trailing spaces, then count characters until the next space or the start of the string.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int lengthOfLastWord(String s) {
        int i = s.length() - 1;
        while (i >= 0 && s.charAt(i) == ' ') i--;
        int len = 0;
        while (i >= 0 && s.charAt(i) != ' ') { len++; i--; }
        return len;
    }
}
