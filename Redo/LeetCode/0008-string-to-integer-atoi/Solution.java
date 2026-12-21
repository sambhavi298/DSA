/*
 * 8. String to Integer (atoi) (Medium)
 *
 * Skip spaces, read the sign, then digits, clamping as soon as the value leaves int range.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public int myAtoi(String s) {
        int i = 0, n = s.length(), sign = 1;
        long v = 0;
        while (i < n && s.charAt(i) == ' ') i++;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-'))
            sign = s.charAt(i++) == '-' ? -1 : 1;
        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            v = v * 10 + (s.charAt(i++) - '0');
            if (sign * v > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign * v < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        }
        return (int) (sign * v);
    }
}
