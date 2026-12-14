public class Main {

    // Pass by value with primitive
    static void changeValue(int x) {
        x = 100;
    }

    // Passing an array reference by value
    static void changeArray(int[] arr) {
        arr[0] = 100;
    }

    // Returning a value
    static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {

        int num = 10;

        changeValue(num);

        System.out.println(num); // 10

        int[] arr = {1, 2, 3};

        changeArray(arr);

        System.out.println(arr[0]); // 100

        int sum = add(10, 20);

        System.out.println(sum); // 30
    }
}
