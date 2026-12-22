
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class Account {

    private final int accountNumber;
    private final String holderName;
    private String pin;
    private double balance;

    private final List<Transaction> transactions = new ArrayList<>();

    public Account(int accountNumber, String holderName,
                   String pin, double initialBalance) {

        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }

        validateInitialBalance(initialBalance);

        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.pin = pin;
        this.balance = initialBalance;
    }

    public abstract String getAccountType();

    private static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }

    private static void validateInitialBalance(double amount) {
        if (amount < 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Invalid initial balance.");
        }
    }

    @Override
    public String toString() {
        return getAccountType() + " Account Number: " + accountNumber
                + ", Holder: " + holderName
                + ", Balance: " + String.format("R%.2f", balance);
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

    public void changePin(String currentPin, String newPin) {

        if (!isPinCorrect(currentPin)) {
            throw new IllegalArgumentException("Current PIN is incorrect.");
        }

        if (!isValidPin(newPin)) {
            throw new IllegalArgumentException(
                    "New PIN must contain exactly 4 digits.");
        }

        if (currentPin.equals(newPin)) {
            throw new IllegalArgumentException(
                    "New PIN cannot be the same as the current PIN.");
        }

        this.pin = newPin;
    }

    // Original deposit method
    public void deposit(double amount) {
        deposit(amount, TransactionType.DEPOSIT);
    }

    // Overloaded deposit method
    public void deposit(double amount, TransactionType type) {

        validateAmount(amount);

        increaseBalance(amount, type);
    }

    // Original withdrawal method
    public void withdraw(double amount) throws InsufficientFundsException {
        withdraw(amount, TransactionType.WITHDRAWAL);
    }

    // Overloaded withdrawal method
    public void withdraw(double amount, TransactionType type)
            throws InsufficientFundsException {

        validateAmount(amount);

        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds.");
        }

        reduceBalance(amount, type);
    }

    // Original reduceBalance method
    protected void reduceBalance(double amount) {
        reduceBalance(amount, TransactionType.WITHDRAWAL);
    }

    // Overloaded reduceBalance method
    protected void reduceBalance(double amount, TransactionType type) {

        balance -= amount;

        transactions.add(
                new Transaction(type, amount, balance)
        );
    }

    protected void increaseBalance(double amount, TransactionType type) {

        balance += amount;

        transactions.add(
                new Transaction(type, amount, balance)
        );
    }

    protected void validateAmount(double amount) {

        if (amount <= 0 || Double.isNaN(amount) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException(
                    "Invalid amount. Amount must be a finite number greater than zero.");
        }
    }
}
