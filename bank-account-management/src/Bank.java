import java.time.LocalDate;
import java.util.Scanner;

public class Bank {
    private Account[] accounts;
    private Transaction[] transactions;
    private int accountCount;
    private int transactionCount;

    public Bank() {
        accounts = new Account[50];
        transactions = new Transaction[200];
        accountCount = 0;
        transactionCount = 0;
    }

    public void createAccount(Scanner sc) {
        if (accountCount >= accounts.length) {
            System.out.println("Bank is full. Cannot create more accounts.");
        }

        System.out.println("== Create account ==");
        System.out.println("Name: ");
        String name = sc.nextLine();

        System.out.println("Starting balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        System.out.println("Account type: 1 - Savings, 2 - Current");
        while (!sc.hasNextInt()) {
            System.out.println("Enter 1 or 2");
            sc.next();
        }
        int type = sc.nextInt();
        sc.nextLine();

        String num = (type == 1 ? "SV" : "CU") + String.format("%03d", accountCount + 1);

        Account account = null;
        if (type == 1) {
            account = new SavingsAccount(num, name, balance);
        } else if (type == 2) {
            account = new CurrentAccount(num, name, balance);
        }
        accounts[accountCount] = account;
        accountCount++;

        System.out.println("Account created successfully!");
        account.displayAccountInfo();

    }

    public Account findAccount(String accountNumber) {
        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountNumber().equals(accountNumber)) {
               return accounts[i];
            }
        }
        return null;
    }

    public void recordTransaction(String type, double amount, String date, String from, String to) {
        if (transactionCount >= transactions.length) {
            return;
        }
        transactions[transactionCount++] = new Transaction(type, amount, date, from, to);
    }

    public void deposit(Scanner sc) {
        System.out.println("Enter account number: ");
        String accNum = sc.nextLine();

        Account account = findAccount(accNum);
        if (account == null) {
            System.out.println("Account not found!");
        }

        System.out.println("Amount to deposit: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        account.deposit(amount);
        recordTransaction("DEPOSIT", amount, LocalDate.now().toString(), accNum, null);
    }

    public void withdraw(Scanner sc) {
        System.out.println("Enter account number: ");
        String accNum = sc.nextLine();

        Account account = findAccount(accNum);
        if (account == null) {
            System.out.println("Account not found!");
        }

        System.out.println("Amount to withdraw: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        account.withdraw(amount);
        recordTransaction("WITHDRAW", amount, LocalDate.now().toString(), accNum, null);

    }

    public void transfer(Scanner sc) {
        System.out.println("From account number: ");
        String fromAcc = sc.nextLine();
        Account fromAccount = findAccount(fromAcc);

        if (fromAccount == null) {
            System.out.println("Account not found!");
        }

        System.out.println("Destination account number: ");
        String toAcc = sc.nextLine();
        Account toAccount = findAccount(toAcc);

        if (toAccount == null) {
            System.out.println("Account not found!");
        }

        System.out.println("Amount to transfer: ");
        double amount = sc.nextDouble();
        sc.nextLine();

        double oldBalance = fromAccount.getBalance();
        fromAccount.withdraw(amount);

        if (fromAccount.getBalance() == oldBalance) {
            System.out.println("Transfer failed. Check funds or limits");
        }

        toAccount.deposit(amount);
        recordTransaction("TRANSFER", amount, LocalDate.now().toString(), fromAcc, toAcc);
        System.out.println("Transfer successful!");
    }

    public void showTransactions() {
        if (transactionCount == 0) {
            System.out.println("No transactions yet!");
        }
        System.out.println("== Transactions ==");
        for (int i = 0; i < transactionCount; i++) {
            System.out.println(transactions[i]);
        }
    }

    public void showAllAccounts() {
        if (accountCount == 0) {
            System.out.println("No accounts yet!");
        }
        System.out.println("----All accounts----");
        for (int i = 0; i < accountCount; i++) {
            System.out.println(accounts[i]);
        }
    }

}
