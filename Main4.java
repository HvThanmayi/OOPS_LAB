import transaction.Account;
import reports.TransactionReport;

public class Main4 {
    public static void main(String[] args) {
        Account account = new Account(1001, 5000);

        account.deposit(1000);
        account.withdraw(750);

        TransactionReport report = new TransactionReport();
        report.displayReport(account);
    }
}