/*
 * 67. Add Binary (Easy)
 *
 * Grade-school addition from the right end of both strings. At each step add the two bits (0 if a string ran out) plus the carry; the new bit is sum % 2 and the carry is sum / 2. Build the result backwards and reverse it, continuing while a carry remains.
 *
 * Time O(max(m, n)), space O(max(m, n)) for the output.
 */
class Solution {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length() - 1, j = b.length() - 1, carry = 0;
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;
            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';
            sb.append(sum % 2);
            carry = sum / 2;
        }
        return sb.reverse().toString();
    }
}
