class Rectangle
{
    //instance method with parameters
    int area(int length, int breadth){
        return length*breadth;
    }
}
public class Paramterized{
    public static void main(String[]args){
        Rectangle r1 = new Rectangle();
        int result = r1.area(10,2);
        System.out.println("area: "+result);
    }
}