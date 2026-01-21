package ATM_System;

import java.util.Scanner;

public class ATM {
    private Account account;
    private Scanner scanner = new Scanner(System.in);

    public ATM(Account account) {
        this.account = account;
    }

    public void start() {
        System.out.print("Enter your Pin: ");
        int enteredPin = scanner.nextInt();

        if (!account.validatePin(enteredPin)) {
            System.out.print("Incorrect PIN");
            return;
        }

        int choice;

        do{
            System.out.println("\n----ATM Menu---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Balance: Shs. " + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    account.deposit(scanner.nextDouble());
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    account.withdraw(scanner.nextDouble());
                    break;
                case 4:
                    System.out.print("Thank you for using the AMT.");
                    break;
                default:
                    System.out.print("Invalid choice, choose again (1-4).");
            
            }
        } while (choice != 4);
        scanner.close();
    }
    
}
