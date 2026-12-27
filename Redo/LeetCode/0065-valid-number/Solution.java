/*
 * 65. Valid Number (Hard)
 *
 * Scan once with three flags: whether a digit has been seen in the current part, whether a decimal point has appeared, and whether an exponent has appeared. A sign is only legal at the start or right after an exponent marker. A dot is illegal after another dot or after an exponent. An exponent needs a digit before it and resets the digit flag, because digits must follow it. The string is valid only if it ends having seen a digit.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public boolean isNumber(String s) {
        boolean digit = false, dot = false, exp = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                digit = true;
            } else if (c == '+' || c == '-') {
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') return false;
            } else if (c == '.') {
                if (dot || exp) return false;
                dot = true;
            } else if (c == 'e' || c == 'E') {
                if (exp || !digit) return false;
                exp = true;
                digit = false;
            } else {
                return false;
            }
        }
        return digit;
    }
}
