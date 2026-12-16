/*
 * Sum of N Natural Numbers
 *
 * Approach 1: Loop - iterate from 1 to n and add each number to sum.
 *             Time: O(n), Space: O(1)
 *
 * Approach 2: Recursion - call itself with n - 1 until the base case.
 *             Time: O(n), Space: O(n) (recursion call stack)
 *
 * Approach 3: Mathematical formula (recommended)
 *             Sum = n(n + 1) / 2
 *             Time: O(1), Space: O(1)
 *
 * Key points
 *  - sum += i is shorthand for sum = sum + i.
 *  - Recursion requires a base case to stop the function calls.
 *  - The formula avoids loops and recursion.
 *  - For large constraints, use long to avoid integer overflow.
 *
 * Remember: when asked for the sum of consecutive natural numbers, look for
 * the formula before using a loop.
 */
public class Main {

    // Approach 1: Loop
    static int findSumLoop(int n) {
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }

        return sum;
    }

    // Approach 2: Recursion
    static int findSumRecursion(int n) {
        if (n == 1) return 1;

        return n + findSumRecursion(n - 1);
    }

    // Approach 3: Formula
    static int findSumFormula(int n) {
        return n * (n + 1) / 2;
    }

    // Formula with long, for large constraints
    static long findSumLong(long n) {
        return n * (n + 1) / 2;
    }

    public static void main(String[] args) {
        int[] tests = {1, 5, 10, 100};

        for (int n : tests) {
            System.out.println(n + " -> loop: " + findSumLoop(n)
                    + ", recursion: " + findSumRecursion(n)
                    + ", formula: " + findSumFormula(n)
                    + ", long: " + findSumLong(n));
        }

        System.out.println(100000 + " -> long: " + findSumLong(100000));
    }
}
