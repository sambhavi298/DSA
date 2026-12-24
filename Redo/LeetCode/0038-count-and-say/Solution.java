/*
 * 38. Count and Say (Medium)
 *
 * Build the sequence iteratively from "1". To get the next term, read the current string left to right, group runs of equal digits, and emit "count" followed by "digit" for each run.
 *
 * Time O(total length of all terms up to n) (term lengths grow roughly 1.3x per step), space O(length of the n-th term).
 */
class Solution {
    public String countAndSay(int n) {
        String cur = "1";
        for (int step = 2; step <= n; step++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < cur.length(); ) {
                int j = i;
                while (j < cur.length() && cur.charAt(j) == cur.charAt(i)) j++;
                sb.append(j - i).append(cur.charAt(i));
                i = j;
            }
            cur = sb.toString();
        }
        return cur;
    }
}
