public class sum2array {
    public static void main(String[] args) {
        int[][] arr = {
                {1, 4, 3},
                {4, 5, 7},
                {2, 8, 9}
        };

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
        }



        System.out.println("Sum of all elements: " + sum);
    }
}
