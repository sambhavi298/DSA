public class Main {
    public static void main(String[] args) {

        // 1D Array
        int[] arr = {10, 20, 30, 40, 50};

        // Access elements
        System.out.println(arr[0]);

        // Traverse array
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        // Enhanced for loop
        for (int num : arr) {
            System.out.println(num);
        }

        // 2D Array
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Traverse 2D array
        for (int i = 0; i < matrix.length; i++) {

            for (int j = 0; j < matrix[i].length; j++) {

                System.out.print(matrix[i][j] + " ");
            }

            System.out.println();
        }

        // Access specific element
        System.out.println(matrix[1][2]); // 6
    }
}
