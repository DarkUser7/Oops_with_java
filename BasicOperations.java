public class BasicOperations
{
    public static void main(String[]args){
        int[] numbers = new int[7];

        //insert
        numbers[0] = 1;
        numbers[1] = 2;
        numbers[2] = 3;
        numbers[3] = 4;
        numbers[4] = 5;
        numbers[5] = 6;
        numbers[6] = 7;
        numbers[7] = 8;

        //Access

        system.out.println("Access index value" + numbers[2]);

        //update
        numbers[2] = 99;
        system.out.println("Updated INDEX" + numbers[2]);

        //Traverse
        system.out.println("Traversing 1D Array");
        for (int i = 0; i < numbers.length; i++){
            system.out.println("Element at index"+ i + numbers[i]);

        }

        //Length
        system.out.println("Length of 1D array:"+ numbers.length);
    }
}