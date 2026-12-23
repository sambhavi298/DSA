/*
 * 28. Find the Index of the First Occurrence in a String (Easy)
 *
 * Use KMP: precompute for the needle the length of the longest prefix that is also a suffix at each position. On a mismatch, fall back using that table instead of restarting, so the haystack pointer never moves backward. (A simple double loop also passes at these limits.)
 *
 * Time O(n + m), space O(m).
 */
class Solution {
    public int strStr(String haystack, String needle) {
        int n = haystack.length(), m = needle.length();
        if (m == 0) return 0;
        int[] lps = new int[m];                    // longest proper prefix that is also suffix
        for (int i = 1, len = 0; i < m; ) {
            if (needle.charAt(i) == needle.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        for (int i = 0, j = 0; i < n; ) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++; j++;
                if (j == m) return i - m;
            } else if (j > 0) j = lps[j - 1];
            else i++;
        }
        return -1;
    }
}
