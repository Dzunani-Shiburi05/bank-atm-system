public class SavingsAccount extends Account {

    private double interestRate;

    @Override
    public String getAccountType() {
        return "Savings";
    }

    public SavingsAccount(int accountNumber, String holderName,
                          String pin, double initialBalance,
                          double interestRate) {

        super(accountNumber, holderName, pin, initialBalance);
        this.interestRate = interestRate;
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