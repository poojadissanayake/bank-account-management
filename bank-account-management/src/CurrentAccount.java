public class CurrentAccount extends Account{

    double overdraftLimit = 200.0;

    public CurrentAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
        }
        double allowedRange = getBalance() + overdraftLimit;
        double projected = getBalance() - amount;
        if (projected < allowedRange) {
            System.out.println("Limit exceeded");
        }
        else {
            setBalance(projected);
            System.out.println(amount + "$ withdrawn successfully. Your new balance is " + getBalance());
        }
    }
}
