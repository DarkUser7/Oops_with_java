class PrimeChecking{
    static boolean isPrime(int num){
        if(num<=1){
            return false;
        }
        for (int i = 2 ; i<= num / 2; i++){
            if(num % i ==0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[]args){
        int n = 29;
        if(isPrime(n)){
            System.out.println(n + " it's a prime number, my friend...");

        }
        else{
            System.out.println( n + " it's not a prime number, my friend...");
        }
    }
}