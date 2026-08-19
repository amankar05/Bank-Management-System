import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Bank Name: ");
        String bankName = sc.nextLine();

        System.out.print("Enter User ID: ");
        int userId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter User Name: ");
        String userName = sc.nextLine();

        System.out.print("Enter Account Number: ");
        long accountNumber = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter Account Type: ");
        String accountType = sc.nextLine();

        System.out.print("Enter Opening Balance: ");
        double balance = sc.nextDouble();

        // Creating bank object
        bank b = new bank(
                bankName,
                userId,
                userName,
                accountNumber,
                accountType,
                balance
        );

        // Display Bank Details
        System.out.println("\n----- Bank Details -----");
        b.displayBankDetails();

        // Display User Details
        System.out.println("\n----- User Details -----");
        b.displayUserDetails();

        // Display Account Details
        System.out.println("\n----- Account Details -----");
        b.displayAccountDetails();

        // Account Summary
        System.out.println("\n----- Account Summary -----");
        String summary = b.createAccountSummary();
        System.out.println(summary);

        // Minimum Balance
        System.out.print("\nEnter Minimum Balance Required: ");
        double minimumBalance = sc.nextDouble();

        boolean result = b.hasMinimumBalance(minimumBalance);

        if (result) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance is not maintained.");
        }

        // Deposit
        System.out.print("\nEnter Deposit Amount: ");
        double depositAmount = sc.nextDouble();

        boolean depositSuccess = b.deposit(depositAmount);

        if (depositSuccess) {
            System.out.println(
                    "Deposit successful. New Balance: " + b.checkBalance()
            );
        } else {
            System.out.println(
                    "Deposit failed. Amount must be greater than zero."
            );
        }

        // Withdraw
        System.out.print("\nEnter Withdrawal Amount: ");
        double withdrawAmount = sc.nextDouble();

        boolean withdrawSuccess = b.withdraw(withdrawAmount);

        if (withdrawSuccess) {
            System.out.println(
                    "Withdrawal successful. New Balance: " + b.checkBalance()
            );
        } else {
            System.out.println(
                    "Withdrawal failed. Invalid amount or insufficient balance."
            );
        }

        // Check Balance
        System.out.println("\nCurrent Balance: " + b.checkBalance());

        sc.close();
    }
}