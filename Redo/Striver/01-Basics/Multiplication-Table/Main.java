/*
 * Multiplication Table
 *
 * Approach 1: Iteration (recommended)
 *  - for loop from 1 to 10, multiply n by the loop variable.
 *  - Time: O(1) (exactly 10 iterations), Space: O(1)
 *
 * Approach 2: Recursion
 *  - Pass the current multiplier i as an extra parameter; stop when i == 11.
 *  - Time: O(1) (exactly 10 calls), Space: O(1) for this fixed depth
 *
 * Key points
 *  - i <= 10 prints the first 10 multiples; n * i calculates each multiple.
 *  - Recursion needs a base condition to stop.
 *  - Use a loop for simple repetitive tasks; recursion is unnecessary here.
 *
 * Pattern: for (int i = 1; i <= limit; i++) is useful for multiplication
 * tables and fixed-range iteration.
 */
public class Main {

    // Approach 1: Iteration
    static void printTable(int n) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + (n * i));
        }
    }

    // Approach 2: Recursion
    static void printTable(int n, int i) {
        if (i == 11) return;

        System.out.println(n + " * " + i + " = " + (n * i));

        printTable(n, i + 1);
    }

    public static void main(String[] args) {
        System.out.println("Iteration:");
        printTable(5);

        System.out.println("Recursion:");
        printTable(5, 1);
    }
}
