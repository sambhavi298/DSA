/*
 * Check Even or Odd
 * Problem: Given an integer n, return true if even and false if odd.
 *
 * Approach 1: Modulus Operator
 *  - Divide the number by 2 and check the remainder.
 *  - Remainder 0 -> Even, remainder 1 or -1 -> Odd.
 *  - Time: O(1), Space: O(1)
 *
 * Approach 2: Bitwise AND (&)
 *  - Even numbers have their last binary bit as 0, odd numbers have 1.
 *  - n & 1 checks the least significant bit (LSB).
 *  - Time: O(1), Space: O(1)
 *
 * Takeaways
 *  - % gives the remainder after division.
 *  - & performs bitwise AND.
 *  - Both approaches work for negative integers too.
 *  - For LeetCode, the shortest and most readable is: return n % 2 == 0;
 */
public class Main {

    // Approach 1: Modulus
    static boolean isEvenModulus(int n) {
        return n % 2 == 0;
    }

    // Approach 2: Bitwise AND
    static boolean isEvenBitwise(int n) {
        return (n & 1) == 0;
    }

    public static void main(String[] args) {
        int[] tests = {4, 7, 0, -3, -8};

        for (int n : tests) {
            System.out.println(n + " -> modulus: " + isEvenModulus(n)
                    + ", bitwise: " + isEvenBitwise(n));
        }
    }
}
