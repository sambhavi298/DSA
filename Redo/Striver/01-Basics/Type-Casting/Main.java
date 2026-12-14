public class Main {
    public static void main(String[] args) {

        // Implicit casting (int to double)
        int a = 10;
        double b = a;

        System.out.println(b);

        // Explicit casting (double to int)
        double x = 10.75;
        int y = (int) x;

        System.out.println(y); // 10

        // Integer division
        int p = 7;
        int q = 2;

        System.out.println(p / q); // 3

        // Floating-point division
        System.out.println((double) p / q); // 3.5

        // Type promotion
        int num = 5;
        double result = num / 2.0;

        System.out.println(result); // 2.5
    }
}
