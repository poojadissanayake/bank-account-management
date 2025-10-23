public class Transaction {
//    "DEPOSIT", "WITHDRAW", "TRANSFER"
    String type;
    double amount;
    String date;
    String fromAccount;
    String toAccount;

    public Transaction(String type, double amount, String date, String fromAccount, String toAccount) {
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
    }

    public String toString() {
        return "Type: " + type +
                ", Date: " + date +
                ", Amount: " + String.format("%.2f", amount) +
                ", From: " + (fromAccount == null ? "-" : fromAccount) +
                ", To: " + (toAccount == null ? "-" : toAccount);
    }
}
