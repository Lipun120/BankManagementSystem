package SimulationOfBankOperation;

import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Account creation
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();
        System.out.print("Enter Account Holder Name: ");
        String accHolder = sc.nextLine();
        System.out.print("Enter Initial Balance: ");
        double initBalance = sc.nextDouble();

        Account acc = new Account(accNum, accHolder, initBalance);

        while (true) {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Print Bank Statement");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = sc.nextDouble();
                acc.deposit(amount);

            } else if (choice == 2) {
                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();
                acc.withdraw(amount);

            } else if (choice == 3) {
                acc.printBankStatement();

            } else if (choice == 4) {
                System.out.println("Thank you for banking with us!");
                break;

            } else {
                System.out.println(" Invalid choice. Please try again.");
            }
        }

        sc.close();
    }
}
