import java.util.Scanner;

// Bank Account Class
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance >= 0) {
            this.balance = initialBalance;
        } else {
            this.balance = 0;
        }
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        balance -= amount;
    }
}

// ATM Class
class ATM {

    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        int choice;

        do {
            System.out.println("\n========== ATM INTERFACE ==========");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;

                case 2:
                    handleDeposit();
                    break;

                case 3:
                    handleWithdraw();
                    break;

                case 4:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    private void checkBalance() {
        System.out.printf("Current Balance: %.2f\n", account.getBalance());
    }

    private void handleDeposit() {

        System.out.print("Enter Deposit Amount: ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        } else {
            account.deposit(amount);
            System.out.println("Deposit Successful.");
            checkBalance();
        }
    }

    private void handleWithdraw() {

        System.out.print("Enter Withdraw Amount: ");
        double amount = scanner.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        } else if (amount > account.getBalance()) {
            System.out.println("Insufficient Balance.");
        } else {
            account.withdraw(amount);
            System.out.println("Withdrawal Successful.");
            checkBalance();
        }
    }
}

// Main Class (File Name = ATMInterface.java)
public class ATMInterface {

    public static void main(String[] args) {

        BankAccount userAccount = new BankAccount(1000.00);

        ATM atmMachine = new ATM(userAccount);

        atmMachine.start();
    }
}