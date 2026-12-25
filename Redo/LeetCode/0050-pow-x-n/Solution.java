/*
 * 50. Pow(x, n) (Medium)
 *
 * Fast exponentiation by squaring: look at the exponent in binary, multiplying the result by the current x for each set bit while squaring x each step. Negative exponents invert x first. Widen n to `long` so negating Integer.MIN_VALUE doesn't overflow.
 *
 * Time O(log |n|), space O(1).
 */
class Solution {
    public double myPow(double x, int n) {
        long e = n;
        if (e < 0) { x = 1 / x; e = -e; }
        double result = 1;
        while (e > 0) {
            if ((e & 1) == 1) result *= x;
            x *= x;
            e >>= 1;
        }
        return result;
    }
}
