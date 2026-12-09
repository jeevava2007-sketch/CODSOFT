import java.util.Scanner;

// Step 4: Class representing the user's bank account
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void credit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void debit(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        }
    }
}

// Step 1: Class representing the ATM machine
class ATM {
    private static final double MAX_WITHDRAWAL = 20000;
    private static final double MAX_DEPOSIT = 50000;

    private final BankAccount account;      // Step 5: ATM connected to the account
    private final Scanner scanner = new Scanner(System.in);

    public ATM(BankAccount account) {
        this.account = account;
    }

    // Step 2: User interface
    private void showMenu() {
        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Withdraw");
        System.out.println("2. Deposit");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Choose an option: ");
    }

    // Step 3: Operations
    public void withdraw(double amount) {
        // Step 6: Validation
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
        } else if (amount > MAX_WITHDRAWAL) {
            System.out.printf("Limit exceeded. Maximum per withdrawal is %.2f.%n", MAX_WITHDRAWAL);
        } else if (amount > account.getBalance()) {
            System.out.println("Insufficient balance. Transaction failed.");
        } else {
            account.debit(amount);
            // Step 7: Messages
            System.out.printf("Withdrawal successful! Please collect your cash: %.2f%n", amount);
            System.out.printf("Remaining balance: %.2f%n", account.getBalance());
        }
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
        } else if (amount > MAX_DEPOSIT) {
            System.out.printf("Limit exceeded. Maximum per deposit is %.2f.%n", MAX_DEPOSIT);
        } else {
            account.credit(amount);
            System.out.printf("Deposit successful! Amount deposited: %.2f%n", amount);
            System.out.printf("New balance: %.2f%n", account.getBalance());
        }
    }

    public void checkBalance() {
        System.out.printf("Your current balance is: %.2f%n", account.getBalance());
    }

    // Reads a double, re-prompting on invalid input
    private double readAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double amount = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(amount)) {
                    return amount;
                }
                System.out.println("Invalid input. Please enter a finite number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    // Main loop connecting the UI to the operations
    public void start() {
        System.out.println("Welcome to the ATM!");
        boolean running = true;

        while (running) {
            showMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    withdraw(readAmount("Enter amount to withdraw: "));
                    break;
                case "2":
                    deposit(readAmount("Enter amount to deposit: "));
                    break;
                case "3":
                    checkBalance();
                    break;
                case "4":
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1-4.");
            }
        }
        scanner.close();
    }
}

public class atmmachin {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(10000);  // starting balance
        ATM atm = new ATM(account);
        atm.start();
    }
}
