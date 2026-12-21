import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts = new ArrayList<>();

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

        if (foundAccount != null) {
            if (foundAccount.isPinCorrect(pin)) {
                return foundAccount;
            }
        }

        return null;
    }

}




