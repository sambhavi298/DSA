/*
 * 344. Reverse String (Easy)
 *
 * Two pointers: swap the characters at both ends and move inward until they meet.
 *
 * Time O(n), space O(1).
 */
class Solution {
    public void reverseString(char[] s) {
        int left = 0;
        int right = s.length - 1;

        while (left < right) {
            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}
