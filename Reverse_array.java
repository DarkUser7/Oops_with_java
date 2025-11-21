public class Reverse_array {
    public static void main(String[] args) {
        int[] arr = {10, 24, 33, 42, 51};
        System.out.println("reversed_arrays:");
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}
