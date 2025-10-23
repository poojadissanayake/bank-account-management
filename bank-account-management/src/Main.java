import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("==== Bank System ====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Show All Accounts");
            System.out.println("6. Show Transactions");
            System.out.println("7. Exit");
            System.out.println("Choose:");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a number between 1 - 7");
                sc.nextLine();
                continue;
            }

            int input = sc.nextInt();
            sc.nextLine();

            switch (input) {
                case 1:
                    bank.createAccount(sc);
                    break;
                case 2:
                    bank.deposit(sc);
                    break;
                case 3:
                    bank.withdraw(sc);
                    break;
                case 4:
                    bank.transfer(sc);
                    break;
                case 5:
                    bank.showAllAccounts();
                    break;
                case 6:
                    bank.showTransactions();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid input!");
            }
        }
        sc.close();
    }
}
