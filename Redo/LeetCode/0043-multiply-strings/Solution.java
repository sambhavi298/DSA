/*
 * 43. Multiply Strings (Medium)
 *
 * Do grade-school multiplication without converting to integers. Digit i of num1 times digit j of num2 contributes to positions i+j (carry) and i+j+1 (digit) in a result array of length m+n. Accumulate, carry as you go, then strip leading zeros.
 *
 * Time O(m*n), space O(m+n).
 */
class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0")) return "0";
        int m = num1.length(), n = num2.length();
        int[] res = new int[m + n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int prod = (num1.charAt(i) - '0') * (num2.charAt(j) - '0') + res[i + j + 1];
                res[i + j + 1] = prod % 10;
                res[i + j] += prod / 10;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int d : res) if (!(sb.length() == 0 && d == 0)) sb.append(d);
        return sb.toString();
    }
}
