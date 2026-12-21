import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final TransactionType type;
    private final double amount;
    private final double balanceAfterTransaction;
    private final LocalDateTime timestamp;

    public Transaction(TransactionType type, double amount,
                       double balanceAfterTransaction) {

        this.type = type;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.timestamp = LocalDateTime.now();
    }

    @Override
    public String toString() {

        return type
                + " | " + String.format("R%.2f", amount)
                + " | Balance: " + String.format("R%.2f", balanceAfterTransaction)
                + " | " + timestamp.format(FORMATTER);
    }

    public TransactionType getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public double getBalanceAfterTransaction() {
        return balanceAfterTransaction;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}