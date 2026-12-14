public class Main {
    public static void main(String[] args) {

        int[] arr = {2, 4, 6, 8, 10};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum = sum + arr[i];

            System.out.println(
                "i = " + i +
                ", arr[i] = " + arr[i] +
                ", sum = " + sum
            );
        }

        System.out.println("Final Sum = " + sum);
    }
}
