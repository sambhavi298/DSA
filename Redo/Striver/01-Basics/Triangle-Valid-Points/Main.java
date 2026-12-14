/*
 * Check Whether Three Points Form a Triangle
 * Three points form a triangle only if they are NOT collinear.
 *
 * Approach 1: Area method (recommended)
 *      2 * Area = x1(y2 - y3) + x2(y3 - y1) + x3(y1 - y2)
 *      area == 0 -> collinear -> no triangle
 *      area != 0 -> valid triangle
 *      Avoids square roots and floating-point distance calculations.
 *
 * Approach 2: Distance formula + triangle inequality
 *      d = sqrt((x2 - x1)^2 + (y2 - y1)^2)
 *      Uses floating point, so it can be unreliable for nearly collinear points.
 *
 * Time: O(1), Space: O(1)
 */
public class Main {

    // Approach 1: Area method
    static boolean isValid(int x1, int y1,
                           int x2, int y2,
                           int x3, int y3) {

        long area = (long) x1 * (y2 - y3)
                  + (long) x2 * (y3 - y1)
                  + (long) x3 * (y1 - y2);

        return area != 0;
    }

    // Approach 2: Distance formula
    static double distance(double x1, double y1,
                           double x2, double y2) {
        return Math.hypot(x2 - x1, y2 - y1);
    }

    static boolean isValid(double[] p1, double[] p2, double[] p3) {
        double a = distance(p1[0], p1[1], p2[0], p2[1]);
        double b = distance(p2[0], p2[1], p3[0], p3[1]);
        double c = distance(p3[0], p3[1], p1[0], p1[1]);

        return a + b > c && a + c > b && b + c > a;
    }

    public static void main(String[] args) {
        // Non-collinear points
        System.out.println(isValid(0, 0, 4, 0, 0, 3));
        System.out.println(isValid(new double[]{0, 0}, new double[]{4, 0}, new double[]{0, 3}));

        // Collinear points
        System.out.println(isValid(0, 0, 1, 1, 2, 2));
        System.out.println(isValid(new double[]{0, 0}, new double[]{1, 1}, new double[]{2, 2}));
    }
}
