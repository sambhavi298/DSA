import java.util.*;

/*
 * Java Program to Find the Largest of Three Numbers
 * Problem: Given three numbers x, y and z, find and return the largest number.
 *
 * Approach 1: Ternary operator   - O(1) time, O(1) space
 * Approach 2: If-Else statements - O(1) time, O(1) space (use >= for equal values)
 * Approach 3: Collections.max()  - O(n) time, O(n) space where n = 3 here;
 *                                  uses extra memory for just three numbers
 * Approach 4: Math.max()         - O(1) time, O(1) space (cleanest for 3 numbers)
 *
 * Takeaways
 *  - Math.max(a, b) compares two values, Math.min(a, b) returns the smaller.
 *  - && means both conditions must be true, || means at least one.
 *  - Use >= instead of > when handling equal maximum values.
 *  - For an array of numbers, use a single traversal (or sort) instead.
 *  - Best: Math.max(Math.max(x, y), z). Practise if-else until you can write
 *    it independently.
 */
public class Main {

    // Approach 1: Ternary operator
    static int largestTernary(int x, int y, int z) {
        int max = (x > y) ? x : y;
        return (max > z) ? max : z;
    }

    // Approach 2: If-Else
    static int largestIfElse(int x, int y, int z) {
        if (x >= y && x >= z) {
            return x;
        } else if (y >= x && y >= z) {
            return y;
        } else {
            return z;
        }
    }

    // Approach 3: Collections.max()
    static int largestCollections(int x, int y, int z) {
        ArrayList<Integer> list = new ArrayList<>();

        list.add(x);
        list.add(y);
        list.add(z);

        return Collections.max(list);
    }

    // Approach 4: Math.max()
    static int largestMath(int x, int y, int z) {
        return Math.max(Math.max(x, y), z);
    }

    public static void main(String[] args) {
        int[][] tests = {{5, 10, 3}, {7, 7, 2}, {-1, -5, -3}, {4, 9, 9}};

        for (int[] t : tests) {
            System.out.println(Arrays.toString(t)
                    + " -> " + largestTernary(t[0], t[1], t[2])
                    + " | " + largestIfElse(t[0], t[1], t[2])
                    + " | " + largestCollections(t[0], t[1], t[2])
                    + " | " + largestMath(t[0], t[1], t[2]));
        }
    }
}
