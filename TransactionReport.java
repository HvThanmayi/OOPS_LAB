package reports;

import transaction.Account;

public class TransactionReport {
    public void displayReport(Account account) {
        System.out.println("\nTransaction Report");
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Balance: Rs. " + account.getBalance());
    }
}