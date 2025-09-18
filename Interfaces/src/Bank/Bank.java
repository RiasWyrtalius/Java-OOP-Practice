package Bank;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    private List<Account> accounts;

    //CONSTRUCTOR
    public Bank() {
        accounts = new ArrayList<>();
    }

    public void addAccount(Account account) {
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public void deposit(Account account, double amount) {
        account.deposit(amount);
    }

    public void withdraw(Account account, double amount) {
        account.withdraw(amount);
    }

    public void printAccountBalance() {
        for (Account acc : accounts) {
            System.out.println("Account Balance: " + acc.getBalance());
        }
    }

}
