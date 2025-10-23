public class SavingsAccount extends Account {

    private double withdrawalLimit = 150.0;

    public SavingsAccount(String accountNumber, String holderName, double balance){
        super(accountNumber, holderName, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
        }
        if (amount > withdrawalLimit) {
            System.out.println("You can't withdraw more than " + withdrawalLimit + " per transaction.");
        }
        if (amount > getBalance()) {
            System.out.println("Insufficient funds. Your current balance is: " + getBalance());
        }
        if (amount < getBalance()) {
            setBalance(getBalance() - amount);
            System.out.println(amount + "$ withdrawn successfully. Your new balance is " + getBalance());
        }
    }
}
