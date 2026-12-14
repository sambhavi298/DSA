import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {

        // Basic input using Scanner
        Scanner sc = new Scanner(System.in);

        int age = sc.nextInt();
        String name = sc.next();

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);

        sc.close();
    }
}
