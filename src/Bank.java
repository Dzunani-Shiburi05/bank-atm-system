
import java.util.ArrayList;

public class Bank {

    private final ArrayList<Account> accounts = new ArrayList<>();

    public void addAccount(Account account) {

        for (Account existingAccount : accounts) {

            if (existingAccount.getAccountNumber() == account.getAccountNumber()) {
                throw new IllegalArgumentException("Account already exists");
            }
        }

        accounts.add(account);
    }

    public Account findAccount(int accountNumber) {

        for (Account validAccount : accounts) {

            if (validAccount.getAccountNumber() == accountNumber) {
                return validAccount;
            }
        }

        return null;
    }

    public Account login(int accountNumber, String pin) {

        Account foundAccount = findAccount(accountNumber);

        if (foundAccount != null && foundAccount.isPinCorrect(pin)) {
            return foundAccount;
        }

        return null;
    }

    // Transfer money between accounts
    public void transfer(Account from, int toAccountNumber, double amount)
            throws InsufficientFundsException {

        if (from == null) {
            throw new IllegalArgumentException("Source account cannot be null.");
        }

        Account to = findAccount(toAccountNumber);

        if (to == null) {
            throw new IllegalArgumentException("Destination account does not exist.");
        }

        if (from.getAccountNumber() == to.getAccountNumber()) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }

        // Withdraw from the sending account first
        from.withdraw(amount, TransactionType.TRANSFER_OUT);

        // Deposit into the receiving account
        to.deposit(amount, TransactionType.TRANSFER_IN);
    }
}