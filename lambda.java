interface hello{
    int saymyname(String name);
}
public class lambda {
    public static void fun1(String name){
        System.out.println(name);
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();

        //lambda expression
        hello h = n->n.length();
        System.out.println("Length of name: " + h.saymyname(name));
        System.out.println("You are goddamn right");
        sc.close();
    }
}