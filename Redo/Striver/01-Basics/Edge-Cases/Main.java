import java.util.*;

public class Main {
    public static void main(String[] args) {

        int[] arr = {10, 20, 20, -5, 0};

        // 1. Empty array
        int[] empty = {};

        System.out.println(empty.length == 0);

        // 2. Single element
        int[] single = {10};

        System.out.println(single[0]);

        // 3. Negative numbers
        int negative = -10;

        System.out.println(negative);

        // 4. Duplicate elements
        HashSet<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        System.out.println(set);

        // 5. Zero
        int zero = 0;

        System.out.println(zero);

        // 6. Integer overflow protection
        int a = Integer.MAX_VALUE;
        long result = (long) a + 1;

        System.out.println(result);

        // 7. Array boundary check
        int index = 2;

        if (index >= 0 && index < arr.length) {
            System.out.println(arr[index]);
        }

        // 8. Null check
        String str = null;

        if (str != null) {
            System.out.println(str.length());
        }
    }
}
