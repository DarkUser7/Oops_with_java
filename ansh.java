public class ansh{
    public static void main(String[] args) {
        int n = 10;
        int one  = 0, second =1;
        System.out.println("Fibonnaci series:");
        for(int i =1;i<n;i++){
            System.out.println(one +" ");
            int third = one;
            one = one+second;
            second = third;
        }
    }
}