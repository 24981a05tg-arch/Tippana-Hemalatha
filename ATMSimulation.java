import java.util.Scanner;

// Account Class
class Account {
    private double balance;
    private int pin;

    public Account(double balance, int pin) {
        this.balance = balance;
        this.pin = pin;
    }

    public boolean verifyPIN(int enteredPIN) {
        return enteredPIN == pin;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited Successfully!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Please Collect Your Cash.");
        }
    }
}

// ATM Class
class ATM {
    private Account account;
    private boolean loggedIn;

    public ATM(Account account) {
        this.account = account;
        loggedIn = false;
    }

    public boolean login(Scanner sc) {
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter ATM PIN: ");
            int enteredPIN = sc.nextInt();

            if (account.verifyPIN(enteredPIN)) {
                loggedIn = true;
                System.out.println("\nLogin Successful!");
                return true;
            } else {
                attempts--;
                System.out.println("Incorrect PIN!");
                System.out.println("Attempts Left: " + attempts);
            }
        }

        System.out.println("Card Blocked! Too Many Incorrect Attempts.");
        return false;
    }

    public void showMenu(Scanner sc) {
        while (loggedIn) {
            System.out.println("\n====== ATM MENU ======");
            System.out.println("1. Balance Check");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Logout");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Balance: ₹" + account.getBalance());
                    break;

                case 2:
                    System.out.print("Enter Deposit Amount: ₹");
                    double deposit = sc.nextDouble();
                    account.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Enter Withdrawal Amount: ₹");
                    double withdraw = sc.nextDouble();
                    account.withdraw(withdraw);
                    break;

                case 4:
                    logout();
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }

    public void logout() {
        loggedIn = false;
        System.out.println("\nThank You for Using Our ATM!");
        System.out.println("Logged Out Successfully.");
    }
}

// Main Class
public class ATMSimulation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initial balance = ₹10000
        // PIN = 1234

        Account account = new Account(10000, 1234);

        ATM atm = new ATM(account);

        if (atm.login(sc)) {
            atm.showMenu(sc);
        }

        sc.close();
    }
}