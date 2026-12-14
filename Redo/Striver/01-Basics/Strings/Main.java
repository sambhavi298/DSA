import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        // String creation
        String str = "Hello";

        System.out.println(str.length());
        System.out.println(str.charAt(0));
        System.out.println(str.toUpperCase());
        System.out.println(str.substring(1, 4));

        // String comparison
        String a = "Java";
        String b = new String("Java");

        System.out.println(a == b);      // false
        System.out.println(a.equals(b)); // true

        // String immutability
        String name = "Hello";

        name.concat(" World");

        System.out.println(name); // Hello

        name = name.concat(" World");

        System.out.println(name); // Hello World

        // Character array
        char[] chars = {'J', 'a', 'v', 'a'};

        System.out.println(chars[0]);

        chars[0] = 'B';

        System.out.println(chars);

        // StringBuilder (mutable)
        StringBuilder sb = new StringBuilder("Hello");

        sb.append(" World");

        sb.reverse();

        System.out.println(sb);
    }
}
