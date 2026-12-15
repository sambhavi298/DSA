/*
 * If-Else-If Ladder (Java)
 * Use: check multiple conditions in sequence and execute the first matching
 * block.
 *
 *      if (condition1) { ... }
 *      else if (condition2) { ... }
 *      else if (condition3) { ... }
 *      else { ... }
 *
 * Example: grade calculation.
 *
 * Key points
 *  - Conditions are evaluated from top to bottom.
 *  - The first true condition executes; the remaining ones are skipped.
 *  - Order matters: check higher ranges before lower ranges.
 *  - else is optional and handles the case where no condition matches.
 *  - No break is required.
 *
 * Time: O(1), Space: O(1)
 */
public class Main {
    public static void main(String[] args) {

        int marks = 80;

        if (marks >= 90)
            System.out.println("Grade A");
        else if (marks >= 75)
            System.out.println("Grade B");
        else if (marks >= 60)
            System.out.println("Grade C");
        else
            System.out.println("Fail");
    }
}
