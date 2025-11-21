class A {
    private String name;
    private int roll;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }
}
public class B {
    public static void main(String[] args) {
        A obj = new A();
        obj.setName("Rohit");
        obj.setRoll(12);
        System.out.println("Your Name : " + obj.getName());
        System.out.println("Roll # : " + obj.getRoll());
    }
}