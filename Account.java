package SimulationOfBankOperation;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Account {
    private String accountNumber;
    private String accountHolder;
    private double balance;
    private List<String[]> transactionHistory; 

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        recordTransaction("OPEN", initialBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            recordTransaction("DEPOSIT", amount);
            System.out.println(" Deposit successful! New balance: " + balance);
        } else {
            System.out.println(" Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            recordTransaction("WITHDRAW", amount);
            System.out.println(" Withdrawal successful! New balance: " + balance);
        } else {
            System.out.println("Invalid withdrawal amount or insufficient balance.");
        }
    }

    private void recordTransaction(String type, double amount) {
        String date = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new Date());
        transactionHistory.add(new String[]{date, type, String.format("%.2f", amount), String.format("%.2f", balance)});
    }

    public void printBankStatement() {
        System.out.println("\n=========== BANK STATEMENT ===========");
        System.out.println("Account No : " + accountNumber);
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("---------------------------------------");
        System.out.printf("%-20s %-10s %-10s %-10s\n", "Date", "Type", "Amount", "Balance");
        System.out.println("---------------------------------------");
        for (String[] record : transactionHistory) {
            System.out.printf("%-20s %-10s %-10s %-10s\n", record[0], record[1], record[2], record[3]);
        }
        System.out.println("---------------------------------------");
        System.out.printf("Current Balance: %.2f\n", balance);
        System.out.println("=======================================\n");
    }
}


