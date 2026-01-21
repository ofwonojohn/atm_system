package ATM_System;

import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        // Store multiple accounts
        HashMap<String, Account> accounts = new HashMap<>();

        accounts.put("123456789", new Account("123456789", 1234, 1000.0));
        accounts.put("987654321", new Account("987654321", 4321, 2500.0));

        ATM atm = new ATM(accounts);
        atm.start();
    }
}
