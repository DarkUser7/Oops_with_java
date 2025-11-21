public class Largest_array {
    public static void main(String args[]) {
        int[]arr = {42,23,47,82,67,99,191};
        int largest = arr[0];
        for(int i =1 ; i< arr.length; i++){
            if(arr[i]>largest){
                largest = arr[i];
            }
        }
        System.out.println("Largest nos. in array is = " + largest);

    }
}