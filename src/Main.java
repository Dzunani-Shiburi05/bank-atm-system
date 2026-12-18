
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {


        Account account = new CurrentAccount(12345, "John", "0123", 1000.00, 0.05);
        System.out.println(account);

        account.deposit(700.00);
        System.out.println("Current balance: " + account.getBalance());

        System.out.println("Correct PIN: " + account.isPinCorrect("0123"));
        System.out.println("Wrong PIN: " + account.isPinCorrect("1550"));

        try {
            account.withdraw(2000.00);

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            account.withdraw(-100);

        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid amount: " + e.getMessage());
        }

        System.out.println("Balance is " + account.getBalance());
        System.out.println("Still running");

        SavingsAccount savingsAccount =
                new SavingsAccount(12345, "John", "0123", 0, 0.05);

        savingsAccount.addInterest();

        SavingsAccount normal =
                new SavingsAccount(1001, "Thandi", "1111", 1000, 0.05);

        normal.addInterest();
        System.out.println(normal);
        System.out.println(savingsAccount);



        ArrayList<Account> accounts = new ArrayList<>();

        accounts.add(new SavingsAccount(1001, "Thandi", "1111", 2000, 0.05));
        accounts.add(new CurrentAccount(1002, "Sipho", "2222", 100, 500));

        for (Account acc : accounts) {

            System.out.println(acc);

            try {
                acc.withdraw(550);
                System.out.println("Withdrawal successful.");

            } catch (InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println("Remaining balance: " + acc.getBalance());
            System.out.println("-------------------------");
        }
    }
}
