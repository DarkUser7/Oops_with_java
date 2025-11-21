import java.util.Scanner;

class Student {
    String name;
    int rollNo, m1, m2, m3;

    Student(String name, int rollNo, int m1, int m2, int m3) {
        this.name = name;
        this.rollNo = rollNo;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    void display() {
        if (m1 < 0 || m2 < 0 || m3 < 0) {
            System.out.println("\nInvalid marks entered!");
            return;
        }

        int total = m1 + m2 + m3;
        double percentage = total / 3.0;

        System.out.println("\n    Student Details");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Marks: " + m1 + ", " + m2 + ", " + m3);
        System.out.println("Total: " + total);
        System.out.printf("Percentage: %.3f%%\n", percentage);
    }
}
public class Student_inheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll No: ");
        int rollNo = sc.nextInt();

        System.out.print("Enter 3 subject marks: ");
        int m1 = sc.nextInt(), m2 = sc.nextInt(), m3 = sc.nextInt();

        Student s = new Student(name, rollNo, m1, m2, m3);
        s.display();

        sc.close();
    }
}
