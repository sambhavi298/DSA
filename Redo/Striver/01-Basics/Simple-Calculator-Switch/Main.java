import java.util.Scanner;

/*
 * Simple Calculator Using Switch Statement
 * Perform an arithmetic operation based on the operator entered by the user.
 *
 * Concepts
 *  - Scanner: takes user input.
 *  - sc.next().charAt(0): reads the first character of the operator.
 *  - switch / case: selects the operation for each operator.
 *  - break: prevents execution from falling into the next case.
 *  - default: handles invalid operators.
 *
 * Time: O(1), Space: O(1)
 *
 * Takeaways
 *  1. Use sc.next().charAt(0) to read a single operator character.
 *  2. Remember break in traditional switch statements.
 *  3. Always handle division by zero.
 *  4. Integer division truncates decimals (5 / 2 = 2); use double if needed.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter operator (+, -, *, /): ");
        char choice = sc.next().charAt(0);

        System.out.print("Enter two numbers: ");
        int x = sc.nextInt();
        int y = sc.nextInt();

        switch (choice) {
            case '+':
                System.out.println(x + y);
                break;

            case '-':
                System.out.println(x - y);
                break;

            case '*':
                System.out.println(x * y);
                break;

            case '/':
                if (y != 0)
                    System.out.println(x / y);
                else
                    System.out.println("Division by zero is not allowed");
                break;

            default:
                System.out.println("Invalid Operator");
        }

        sc.close();
    }
}
