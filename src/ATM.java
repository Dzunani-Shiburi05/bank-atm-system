
import java.util.Scanner;

public class ATM {

    private final Bank bank;
    private final Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        Account account = login();

        if (account == null) {
            System.out.println("Too many failed attempts.");
            return;
        }

        runMenu(account);
    }

    private Account login() {

        int attempts = 0;

        while (attempts < 3) {

            try {
                int accountNumber =
                        Integer.parseInt(readText("Enter Account Number:"));

                String pin = readText("Enter PIN:");

                Account loggedInAccount = bank.login(accountNumber, pin);

                if (loggedInAccount != null) {
                    System.out.println("Successful login!");
                    return loggedInAccount;
                } else {
                    System.out.println("Login unsuccessful. Try again.");
                    attempts++;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid account number. Numbers only.");
                attempts++;
            }
        }

        return null;
    }

    private void runMenu(Account account) {

        boolean running = true;

        while (running) {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transaction History");
            System.out.println("5. Change PIN");
            System.out.println("6. Transfer");
            System.out.println("7. Exit");
            System.out.print("Choose an option: ");

            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        checkBalance(account);
                        break;

                    case 2:
                        deposit(account);
                        break;

                    case 3:
                        withdraw(account);
                        break;

                    case 4:
                        showHistory(account);
                        break;

                    case 5:
                        changePin(account);
                        break;

                    case 6:
                        transfer(account);
                        break;

                    case 7:
                        running = false;
                        System.out.println("Thank you for using our ATM. Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid option. Please choose 1-7.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid menu number.");
            }
        }
    }

    private void checkBalance(Account account) {

        System.out.println("Current Balance: "
                + String.format("R%.2f", account.getBalance()));
    }

    private void deposit(Account account) {

        try {
            double amount = readAmount("Enter deposit amount:");

            account.deposit(amount);

            System.out.println("Deposit successful!");
            System.out.println("New Balance: "
                    + String.format("R%.2f", account.getBalance()));

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private void withdraw(Account account) {

        try {
            double amount = readAmount("Enter withdrawal amount:");

            account.withdraw(amount);

            System.out.println("Withdrawal successful!");
            System.out.println("New Balance: "
                    + String.format("R%.2f", account.getBalance()));

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    private void transfer(Account account) {

        try {
            int destinationAccount = Integer.parseInt(
                    readText("Enter destination account number:"));

            double amount = readAmount("Enter transfer amount:");

            bank.transfer(account, destinationAccount, amount);

            System.out.println("Transfer successful!");
            System.out.println("Transferred: "
                    + String.format("R%.2f", amount));
            System.out.println("New Balance: "
                    + String.format("R%.2f", account.getBalance()));

        } catch (NumberFormatException e) {
            System.out.println("Invalid account number. Numbers only.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());

        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }

    private void showHistory(Account account) {

        if (account.getTransactions().isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        System.out.println("\n===== TRANSACTION HISTORY =====");

        for (Transaction transaction : account.getTransactions()) {
            System.out.println(transaction);
        }
    }

    private void changePin(Account account) {

        String currentPin = readText("Enter current PIN:");
        String newPin = readText("Enter new PIN (4 digits):");
        String confirmPin = readText("Confirm new PIN:");

        if (!newPin.equals(confirmPin)) {
            System.out.println("PINs do not match. PIN not changed.");
            return;
        }

        try {
            account.changePin(currentPin, newPin);
            System.out.println("PIN changed successfully.");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private String readText(String prompt) {

        System.out.println(prompt);
        return scanner.nextLine();
    }

    private double readAmount(String prompt) {

        while (true) {
            try {
                return Double.parseDouble(readText(prompt));

            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }
    }
}
