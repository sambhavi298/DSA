/*
 * 9. Palindrome Number (Easy)
 *
 * Reverse only the second half of the digits and compare with the first half.
 *
 * Time O(log x), space O(1).
 */
class Solution {
    public boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int half = 0;
        while (x > half) {
            half = half * 10 + x % 10;
            x /= 10;
        }
        return x == half || x == half / 10;
    }
}
