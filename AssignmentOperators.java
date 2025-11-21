 public class AssignmentOperators {
    public static void main(String[] args) {
        int a;


        a = 10;
        System.out.println("=  : a = " + a);


        a += 5;
        System.out.println("+= : " + a);


        a -= 3;
        System.out.println("-= : " + a);


        a *= 2;
        System.out.println("*= : " + a);


        a /= 4;
        System.out.println("/= : " + a);


        a %= 3;
        System.out.println("%= : " + a);


        a = 5;
        a &= 3;
        System.out.println("&= : " + a);


        a = 5;
        a |= 3;
        System.out.println("|= : " + a);


        a = 5;
        a ^= 3;
        System.out.println("^= : " + a);


        a = 5;
        a <<= 1;
        System.out.println("<<= : " + a);


        a = 5;
        a >>= 1;
        System.out.println(">>= : " + a);

        a = -5;
        a >>>= 1;
        System.out.println(">>>= : " + a);
    }
}
