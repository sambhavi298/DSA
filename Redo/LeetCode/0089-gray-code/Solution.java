import java.util.*;

/*
 * 89. Gray Code (Medium)
 *
 * There is a closed-form rule: the `i`-th Gray code is `i ^ (i >> 1)`. Consecutive values of `i` then differ in exactly one bit, and the sequence starts at 0. So just generate all `2^n` values. Because the sequence is cyclic, the last and first values differ by one bit as well.
 *
 * Time O(2^n), space O(1) beyond the output.
 */
class Solution {
    public List<Integer> grayCode(int n) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < (1 << n); i++) res.add(i ^ (i >> 1));
        return res;
    }
}
