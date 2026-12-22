public class CurrentAccount extends Account {

    private final double overdraftLimit;

    public CurrentAccount(int accountNumber, String holderName,
                          String pin, double initialBalance,
                          double overdraftLimit) {

        super(accountNumber, holderName, pin, initialBalance);

        if (overdraftLimit < 0 || Double.isNaN(overdraftLimit)
                || Double.isInfinite(overdraftLimit)) {
            throw new IllegalArgumentException("Invalid overdraft limit.");
        }

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String getAccountType() {
        return "Current";
    }

    @Override
    public void withdraw(double amount, TransactionType type)
            throws InsufficientFundsException {

        validateWithdrawalType(type);
        validateAmount(amount);

        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientFundsException("Overdraft limit exceeded.");
        }

        reduceBalance(amount, type);
    }

    @Override
    public String toString() {
        return super.toString()
                + ", Overdraft Limit: " + String.format("R%.2f", overdraftLimit);
    }
}