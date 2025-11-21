import java.util.Scanner;

public class Question1{
    public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter student's name:");
    String name = sc.nextLine();
    System.out.println("Enter student's age:");
    int age = sc.nextInt();
    System.out.println("Enter student's cgpa:");
    double cgpa = sc.nextDouble();
    System.out.println("Enter student's grade:");
    double grade = sc.next().charAt(0);

    System.out.println("\n_student information_");
    System.out.println("Name  : " + name);
    System.out.println("Age   : " + age);
    System.out.printf("cgpa  : %.2f\n", cgpa);
    System.out.println("Grade : " + grade);

    }
}