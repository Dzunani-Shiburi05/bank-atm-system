
public class CurrentAccount extends Account {

    @Override
    public String getAccountType(){
        return "Current";


    }

    private double overdraftLimit;

    public CurrentAccount(int accountNumber, String holderName,
                          String pin, double initialBalance, double overdraftLimit) {

        super(accountNumber, holderName, pin, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientFundsException("Overdraft limit exceeded.");
        }

        reduceBalance(amount);
    }

    @Override
    public String toString() {
        return super.toString() + ", Overdraft Limit: " + overdraftLimit;
    }
}
