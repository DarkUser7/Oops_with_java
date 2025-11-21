import java.util.Scanner;
public class game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.nextLine();
        String B;

        switch (A) {
            case "rock":
                B = "paper";
                break;
            case "paper":
                B = "scissors";
                break;
            case "scissors":
                B = "rock";
                break;
            default:
                B = "not a valid move";
        }

        System.out.println(B);
    }
}
