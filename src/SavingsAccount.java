public class SavingsAccount extends Account {

    private final double interestRate;

    public SavingsAccount(int accountNumber, String holderName,
                          String pin, double initialBalance,
                          double interestRate) {

        super(accountNumber, holderName, pin, initialBalance);

        if (interestRate < 0 || Double.isNaN(interestRate)
                || Double.isInfinite(interestRate)) {
            throw new IllegalArgumentException("Invalid interest rate.");
        }

        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    public void addInterest() {

        if (getBalance() > 0) {

            double interest = getBalance() * interestRate;

            increaseBalance(interest, TransactionType.INTEREST);
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Interest Rate: " + interestRate;
    }
}