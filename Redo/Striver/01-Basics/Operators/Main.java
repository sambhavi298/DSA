public class Main {
    public static void main(String[] args) {

        int a = 10;
        int b = 3;

        // Arithmetic operators
        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        // Relational operators
        System.out.println(a > b);
        System.out.println(a == b);

        // Logical operators
        System.out.println(a > 5 && b < 5);
        System.out.println(a < 5 || b < 5);
        System.out.println(!(a > b));

        // Assignment operators
        a += 5;
        a -= 2;

        // Increment and decrement
        System.out.println(++a); // Pre-increment
        System.out.println(b++); // Post-increment

        // Operator precedence
        int result = 10 + 5 * 2;

        System.out.println(result); // 20

        // Parentheses change precedence
        int result2 = (10 + 5) * 2;

        System.out.println(result2); // 30
    }
}
