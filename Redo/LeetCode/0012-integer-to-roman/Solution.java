/*
 * 12. Integer to Roman (Medium)
 *
 * Greedy: keep a table of values including the subtractive pairs (900, 400, 90, 40, 9, 4), and repeatedly take the largest value that still fits.
 *
 * Time O(1) (bounded by the 13 table entries and the input limit of 3999), space O(1).
 */
class Solution {
    public String intToRoman(int num) {
        int[] v = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] s = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < v.length; i++) {
            while (num >= v[i]) {
                sb.append(s[i]);
                num -= v[i];
            }
        }
        return sb.toString();
    }
}
