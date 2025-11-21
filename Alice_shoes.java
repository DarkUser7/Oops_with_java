public class Alice_shoes {
    public static void main(String[] args) {
        int[]arr = {12,21,3,4};
        int count = 0;
        for (int i =0; i<arr.length; i++){
            if(arr[i]%3==0){
                count++;
            }
        }
        System.out.println(count);
    }
}