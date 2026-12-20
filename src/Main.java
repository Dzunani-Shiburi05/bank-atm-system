import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        SavingsAccount savingsAccount =
                new SavingsAccount(1001, "Thandi", "1111", 1000, 0.05);

        System.out.println(savingsAccount);

        // Deposit
        savingsAccount.deposit(500);

        // Successful withdrawal
        try {
            savingsAccount.withdraw(200);

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Invalid withdrawal
        try {
            savingsAccount.withdraw(5000);

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Add interest
        savingsAccount.addInterest();

        // Display transaction history
        System.out.println("\n========== TRANSACTION HISTORY ==========");

        for (Transaction t : savingsAccount.getTransactions()) {
            System.out.println(t);
        }

        System.out.println("\nFinal balance: " + savingsAccount.getBalance());


        // Testing CurrentAccount
        CurrentAccount currentAccount =
                new CurrentAccount(1002, "Sipho", "2222", 1000, 500);

        try {
            currentAccount.withdraw(1200);
            System.out.println("\nCurrent account withdrawal successful.");

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println(currentAccount);

        System.out.println("\n========== CURRENT ACCOUNT TRANSACTIONS ==========");

        for (Transaction t : currentAccount.getTransactions()) {
            System.out.println(t);
        }
    }
}