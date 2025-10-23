public class Account {
//    private for encapsulation
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

//    protected setter to let subclasses update safely
    protected void setBalance(double newBalance) {
        this.balance = newBalance;
    }

    public void displayAccountInfo() {
        System.out.println("== Account details ==");
        System.out.println("Account holder: " + holderName);
        System.out.println("Account number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }
        balance += amount;
        System.out.println("Deposited: " + amount + ". New balance: " + balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient funds. Current balance: " + balance);
            return;
        }
        if (amount < balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount + ". New balance: " + balance);
        }

    }

    @Override
    public String toString() {
        return "Account{holder='" + holderName +
                "', number='" + accountNumber +
                "', balance=" + String.format("%.2f", balance) + "}";
    }
}
