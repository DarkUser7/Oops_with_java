import java.util.Scanner;

class Person {
    String name;
    int age;
}

class Employee extends Person {
    String empId, designation;
}

class Salary extends Employee {
    double basic, hra, da;

    void calculateGross() {
        double gross = basic + hra + da;
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("EmpID: " + empId);
        System.out.println("Designation: " + designation);
        System.out.println("Gross Salary: " + gross);
    }
}

public class employee_inheritance {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Salary s = new Salary();
        s.name = sc.nextLine();
        s.age = sc.nextInt(); sc.nextLine();
        s.empId = sc.nextLine();
        s.designation = sc.nextLine();
        s.basic = sc.nextDouble();
        s.hra = sc.nextDouble();
        s.da = sc.nextDouble();

        s.calculateGross();
        sc.close();
    }
}
