import java.util.*;

/*
 * 60. Permutation Sequence (Hard)
 *
 * Use the factorial number system. With k converted to 0-based, the first digit is index k / (n-1)! in the sorted list of remaining digits; remove it, set k to k % (n-1)!, and repeat for the remaining positions. No permutations are generated.
 *
 * Time O(n^2) (list removal), space O(n).
 */
class Solution {
    public String getPermutation(int n, int k) {
        int[] fact = new int[n + 1];
        fact[0] = 1;
        for (int i = 1; i <= n; i++) fact[i] = fact[i - 1] * i;
        List<Integer> digits = new ArrayList<>();
        for (int i = 1; i <= n; i++) digits.add(i);
        k--;
        StringBuilder sb = new StringBuilder();
        for (int i = n; i >= 1; i--) {
            int idx = k / fact[i - 1];
            sb.append(digits.remove(idx));
            k %= fact[i - 1];
        }
        return sb.toString();
    }
}
