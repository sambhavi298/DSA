import java.util.ArrayList;

/*
 * Find Roots of a Quadratic Equation
 * For ax^2 + bx + c = 0:
 *      D = b^2 - 4ac
 *      x = (-b +- sqrt(D)) / (2a)
 *
 * Discriminant
 *  - D > 0  : two distinct real roots
 *  - D == 0 : two equal real roots
 *  - D < 0  : imaginary roots; return [-1]
 *
 * Java concepts
 *  - Math.sqrt(d)  : square root
 *  - Math.floor(x) : rounds down to the nearest integer
 *  - 2.0 * a       : ensures floating-point division
 *  - Math.max / Math.min : larger root first, smaller root second
 *
 * Time: O(1), Auxiliary Space: O(1)
 *
 * Takeaways
 *  - Remember the discriminant b*b - 4*a*c and check if it is negative first.
 *  - Use long for the discriminant to reduce the risk of integer overflow.
 *  - Floor both roots and return them in decreasing order.
 */
public class Main {

    static ArrayList<Integer> quadraticRoots(int a, int b, int c) {
        ArrayList<Integer> roots = new ArrayList<>();

        long d = (long) b * b - 4L * a * c;

        if (d < 0) {
            roots.add(-1);
            return roots;
        }

        double r1 = (-b + Math.sqrt(d)) / (2.0 * a);
        double r2 = (-b - Math.sqrt(d)) / (2.0 * a);

        int root1 = (int) Math.floor(r1);
        int root2 = (int) Math.floor(r2);

        roots.add(Math.max(root1, root2));
        roots.add(Math.min(root1, root2));

        return roots;
    }

    public static void main(String[] args) {
        int[][] tests = {{1, -2, 1}, {1, 7, 12}, {1, 1, 1}, {1, -7, 12}};

        for (int[] t : tests) {
            System.out.println(t[0] + ", " + t[1] + ", " + t[2]
                    + " -> " + quadraticRoots(t[0], t[1], t[2]));
        }
    }
}
