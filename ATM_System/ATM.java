package ATM_System;

import java.util.HashMap;
import java.util.Scanner;

public class ATM {
    private HashMap<String, Account> accounts;
    private Scanner scanner = new Scanner(System.in);

    public ATM(HashMap<String, Account> accounts) {
        this.accounts = accounts;
    }

    public void start() {
        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();

        Account account = accounts.get(accNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        int attempts = 0;
        boolean authenticated = false;

        // PIN attempt limit = 3
        while (attempts < 3) {
            System.out.print("Enter PIN: ");
            int enteredPin = scanner.nextInt();

            if (account.validatePin(enteredPin)) {
                authenticated = true;
                break;
            } else {
                attempts++;
                System.out.println(
                    "Incorrect PIN. Attempts left: " + (3 - attempts)
                );
            }
        }

        // Failed all attempts
        if (!authenticated) {
            System.out.println("Too many incorrect PIN attempts. Session ended.");
            return; // logout → attempts reset next time
        }

        int choice;
        do {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: Shs. " + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount: ");
                    account.deposit(scanner.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter amount: ");
                    account.withdraw(scanner.nextDouble());
                    break;
                case 4:
                    account.printTransactionHistory();
                case 5:
                    System.out.println("Thank you for using the ATM.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

    
    }
}
