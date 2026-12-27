/*
 * 66. Plus One (Easy)
 *
 * Add one starting from the least significant digit. A digit below 9 just increments and we are done; a 9 becomes 0 and the carry moves left. If every digit was 9, the result is a 1 followed by zeros, one longer than the input.
 *
 * Time O(n), space O(1) (O(n) only in the all-9s case).
 */
class Solution {
    public int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] res = new int[digits.length + 1];
        res[0] = 1;
        return res;
    }
}
