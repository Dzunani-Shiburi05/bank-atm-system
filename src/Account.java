import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {

    public abstract String getAccountType();

    private int accountNumber;
    private String holderName;
    private String pin;
    private double balance;

    private final List<Transaction> transactions = new ArrayList<>();

    public Account(int accountNumber, String holderName,
                   String pin, double initialBalance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = initialBalance;
    }

    @Override
    public String toString() {

        return getAccountType() + " Account Number: " + accountNumber
                + ", Holder: " + holderName
                + ", Balance: " + balance;
    }

    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public boolean isPinCorrect(String enteredPin) {
        return enteredPin != null && this.pin.equals(enteredPin);
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount.");
        }

        increaseBalance(amount, TransactionType.DEPOSIT);
    }

    public void withdraw(double amount) throws InsufficientFundsException {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds.");
        }

        reduceBalance(amount);
    }

    protected void reduceBalance(double amount) {

        balance -= amount;

        transactions.add(
                new Transaction(TransactionType.WITHDRAWAL, amount, balance)
        );
    }

    protected void increaseBalance(double amount, TransactionType type) {

        balance += amount;

        transactions.add(
                new Transaction(type, amount, balance)
        );
    }
}