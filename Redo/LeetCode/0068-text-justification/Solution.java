import java.util.*;

/*
 * 68. Text Justification (Hard)
 *
 * Greedily pack as many words as fit on a line (counting one space between each). Then format the line: the last line and any single-word line are left-justified and padded with trailing spaces; every other line spreads the leftover spaces across the gaps evenly, with the extra spaces going to the leftmost gaps.
 *
 * Time O(total characters), space O(maxWidth) per line beyond the output.
 */
class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res = new ArrayList<>();
        int i = 0, n = words.length;
        while (i < n) {
            int j = i, len = 0;
            while (j < n && len + words[j].length() + (j - i) <= maxWidth) {
                len += words[j].length();
                j++;
            }
            int gaps = j - i - 1;
            StringBuilder sb = new StringBuilder(words[i]);
            if (j == n || gaps == 0) {
                for (int k = i + 1; k < j; k++) sb.append(' ').append(words[k]);
                while (sb.length() < maxWidth) sb.append(' ');
            } else {
                int spaces = maxWidth - len;
                int each = spaces / gaps, extra = spaces % gaps;
                for (int k = i + 1; k < j; k++) {
                    int pad = each + (k - i <= extra ? 1 : 0);
                    for (int p = 0; p < pad; p++) sb.append(' ');
                    sb.append(words[k]);
                }
            }
            res.add(sb.toString());
            i = j;
        }
        return res;
    }
}
