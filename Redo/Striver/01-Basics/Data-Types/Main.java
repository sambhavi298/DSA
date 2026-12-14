public class Main {
    public static void main(String[] args) {

        byte a = 100;
        short b = 30000;
        int c = 2000000000;
        long d = 9000000000L;

        float e = 10.5f;
        double f = 20.56789;

        char ch = 'A';
        boolean flag = true;

        System.out.println("byte: " + a);
        System.out.println("short: " + b);
        System.out.println("int: " + c);
        System.out.println("long: " + d);
        System.out.println("float: " + e);
        System.out.println("double: " + f);
        System.out.println("char: " + ch);
        System.out.println("boolean: " + flag);

        // Integer overflow
        int x = Integer.MAX_VALUE;

        System.out.println("Maximum int: " + x);
        System.out.println("After overflow: " + (x + 1));
    }
}
