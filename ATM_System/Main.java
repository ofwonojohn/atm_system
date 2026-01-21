package ATM_System;

public class Main {
    public static void main(String[] args) {
        Account account = new Account("123456789", 1234, 1000.0);
        ATM atm = new ATM(account);
        atm.start();
    }
    
}
