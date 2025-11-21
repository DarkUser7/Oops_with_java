public class instance_sum {
    public int add(int a, int b) {
        return a + b;
    }
    public static void main(String[] args) {
        instance_sum calculator = new instance_sum();

        int result = calculator.add(10, 20);

        System.out.println("Sum = " + result);
    }
}
