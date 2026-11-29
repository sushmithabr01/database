import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BankAccountDAO dao = new BankAccountDAO();

        SavingsAccount s1 = new SavingsAccount(
            101, "Sushmitha", 10000
        );

        CurrentAccount c1 = new CurrentAccount(
            102, "Rahul", 20000
        );

        dao.insertAccount(s1, "Savings");
        dao.insertAccount(c1, "Current");

        System.out.print("Enter Account ID: ");
        int id = sc.nextInt();

        BankAccount account = dao.getAccountById(id);

        if (account != null) {

            System.out.println("\n----- ACCOUNT DETAILS -----");

            System.out.println("Account ID: " + account.getAccountId());
            System.out.println("Customer Name: " + account.getCustomerName());
            System.out.println("Balance: " + account.getBalance());

            System.out.println("Interest: " + account.calculateInterest());

            System.out.println("\n1. Deposit");
            System.out.println("2. Withdraw");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            if (choice == 1) {

                dao.deposit(id, amount);

            } else if (choice == 2) {

                dao.withdraw(id, amount);

            } else {

                System.out.println("Invalid Choice");
            }

        } else {

            System.out.println("Account Not Found");
        }

        sc.close();
    }
}