import java.util.*;

/*
 * 93. Restore IP Addresses (Medium)
 *
 * Backtracking over where to cut the string into 4 parts. Each part must be 1-3 digits, have no leading zero (unless it is exactly `"0"`), and be at most 255. Prune early: with `k` parts still to place, the remaining characters must number between `k` and `3k`. When 4 parts are placed with nothing left over, record the address.
 *
 * Time O(1), since there are at most 3^4 cuts to try. Space O(1) apart from the output.
 */
class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        build(s, 0, 0, new StringBuilder(), res);
        return res;
    }

    private void build(String s, int pos, int parts, StringBuilder sb, List<String> res) {
        int remaining = s.length() - pos;
        int left = 4 - parts;
        if (remaining < left || remaining > 3 * left) return;
        if (parts == 4) {
            res.add(sb.toString());
            return;
        }
        int base = sb.length();
        int val = 0;
        for (int len = 1; len <= 3 && pos + len <= s.length(); len++) {
            val = val * 10 + (s.charAt(pos + len - 1) - '0');
            if (len > 1 && s.charAt(pos) == '0') break;
            if (val > 255) break;
            if (parts > 0) sb.append('.');
            sb.append(s, pos, pos + len);
            build(s, pos + len, parts + 1, sb, res);
            sb.setLength(base);
        }
    }
}
