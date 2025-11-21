import java.util.Scanner;

class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        setAccountNumber(accountNumber);
        setBalance(balance);
    }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) {
        if (accountNumber != null && !accountNumber.isEmpty())
            this.accountNumber = accountNumber;
    }

    public double getBalance() { return balance; }
    public void setBalance(double balance) {
        if (balance >= 0) this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: INR " + amount);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: INR " + amount);
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    public void displayBalance() {
        System.out.println("Account: " + accountNumber + " | Balance: INR " + balance);
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        System.out.print("Enter Initial Balance: ");
        double initBal = sc.nextDouble();

        BankAccount account = new BankAccount(accNum, initBal);
        account.displayBalance();

        System.out.print("Enter amount to deposit: ");
        account.deposit(sc.nextDouble());

        System.out.print("Enter amount to withdraw: ");
        account.withdraw(sc.nextDouble());

        account.displayBalance();

        sc.close();
    }
}
