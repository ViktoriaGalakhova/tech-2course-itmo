package com.example.atm;

import java.math.BigDecimal;
import java.util.Scanner;


public class ATMConsole {
    /**
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the account ID to create a new bank account:");
        String accountId = scanner.nextLine();

        var account = new BankAccount(accountId);
        System.out.println("Account created. ID: " + account.getAccountId());

        boolean running = true;
        while (running) {
            System.out.println("\\nChoose an operation:");
            System.out.println("1 - Check balance");
            System.out.println("2 - Deposit funds");
            System.out.println("3 - Withdraw funds");
            System.out.println("4 - View operation history");
            System.out.println("0 - Exit");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        System.out.println("Current balance: " + account.getBalance());
                        break;
                    case "2":
                        System.out.println("Enter the amount to deposit:");
                        BigDecimal depositAmount = new BigDecimal(scanner.nextLine());
                        account.deposit(depositAmount);
                        System.out.println("Deposit successful. New balance: " + account.getBalance());
                        break;
                    case "3":
                        System.out.println("Enter the amount to withdraw:");
                        BigDecimal withdrawAmount = new BigDecimal(scanner.nextLine());
                        account.withdraw(withdrawAmount);
                        System.out.println("Withdrawal successful. New balance: " + account.getBalance());
                        break;
                    case "4":
                        System.out.println("Operation history:");
                        for (Operation op : account.getOperations()) {
                            System.out.println(op);
                        }
                        break;
                    case "0":
                        running = false;
                        System.out.println("Exiting the program.");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (InvalidAmountException | InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid number format.");
            }
        }
        scanner.close();
    }
}
