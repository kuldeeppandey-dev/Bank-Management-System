import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class BankAccount {

    private int accountNumber;
    private String name;
    private double balance;

    // Constructor
    BankAccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Money deposited successfully.");
            System.out.printf("New balance: %.2f%n", balance);
        } else {
            System.out.println("Invalid amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else {
            balance = balance - amount;
            System.out.println("Money withdrawn successfully.");
            System.out.printf("Remaining balance: %.2f%n", balance);
        }
    }

    public void displayAccount() {
        System.out.println("----------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + name);
        System.out.printf("Balance        : %.2f%n", balance);
        System.out.println("----------------------------");
    }
}

public class bankmanagementsystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<BankAccount> accounts = new ArrayList<>();

    // Safe integer reader
    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    // Safe double reader
    static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid amount.");
            }
        }
    }

    public static void createAccount() {

        System.out.println("\n===== CREATE ACCOUNT =====");

        int accountNumber = readInt("Enter account number: ");

        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                System.out.println("Account number already exists.");
                return;
            }
        }

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        double initialDeposit = readDouble("Enter initial deposit: ");

        if (initialDeposit < 0) {
            System.out.println("Invalid initial deposit.");
            return;
        }

        BankAccount newAccount = new BankAccount(accountNumber, name, initialDeposit);
        accounts.add(newAccount);

        System.out.println("Account created successfully!");
    }

    public static BankAccount findAccount(int accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public static void depositMoney() {

        System.out.println("\n===== DEPOSIT MONEY =====");

        int accountNumber = readInt("Enter account number: ");
        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = readDouble("Enter amount to deposit: ");
        account.deposit(amount);
    }

    public static void withdrawMoney() {

        System.out.println("\n===== WITHDRAW MONEY =====");

        int accountNumber = readInt("Enter account number: ");
        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        double amount = readDouble("Enter amount to withdraw: ");
        account.withdraw(amount);
    }

    public static void checkBalance() {

        System.out.println("\n===== CHECK BALANCE =====");

        int accountNumber = readInt("Enter account number: ");
        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.println("Account Holder: " + account.getName());
        System.out.printf("Current Balance: %.2f%n", account.getBalance());
    }

    public static void showAccountDetails() {

        System.out.println("\n===== ACCOUNT DETAILS =====");

        int accountNumber = readInt("Enter account number: ");
        BankAccount account = findAccount(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.displayAccount();
    }

    public static void showAllAccounts() {

        System.out.println("\n===== ALL ACCOUNTS =====");

        if (accounts.isEmpty()) {
            System.out.println("No accounts available.");
            return;
        }

        for (BankAccount account : accounts) {
            account.displayAccount();
        }
    }

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n");
            System.out.println("================================");
            System.out.println("      BANK MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Account Details");
            System.out.println("6. Show All Accounts");
            System.out.println("7. Exit");

            System.out.println("================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    createAccount();
                    break;

                case 2:
                    depositMoney();
                    break;

                case 3:
                    withdrawMoney();
                    break;

                case 4:
                    checkBalance();
                    break;

                case 5:
                    showAccountDetails();
                    break;

                case 6:
                    showAllAccounts();
                    break;

                case 7:
                    System.out.println("Thank you for using Bank Management System.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}