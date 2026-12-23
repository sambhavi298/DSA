/*
 * 29. Divide Two Integers (Medium)
 *
 * Work with positive `long` values and subtract shifted copies of the divisor: for shift from 31 down to 0, if the divisor shifted left by that amount still fits in what remains, subtract it and add 2^shift to the quotient. Apply the sign at the end, and handle the single overflow case (MIN_VALUE / -1) up front.
 *
 * Time O(1) (32 iterations), space O(1).
 */
class Solution {
    public int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean negative = (dividend < 0) != (divisor < 0);
        long a = Math.abs((long) dividend), b = Math.abs((long) divisor);
        long result = 0;
        for (int shift = 31; shift >= 0; shift--) {
            if ((a >> shift) >= b) {              // b << shift fits into what's left of a
                a -= b << shift;
                result += 1L << shift;
            }
        }
        return negative ? (int) -result : (int) result;
    }
}
