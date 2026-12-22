# ATM Banking System

A console-based ATM application written in Java to practise and demonstrate Object-Oriented Programming (OOP). It simulates everyday banking: logging in, depositing, withdrawing, transferring money, changing a PIN and viewing a transaction history, with different rules for savings and current accounts.

## Features

- **Secure login:** account number and 4-digit PIN, with a maximum of 3 attempts.
- **Balance enquiry:** view the current balance.
- **Deposits and withdrawals:** with validation of every amount (no zero, negative, `NaN` or infinite values).
- **Overdraft facility:** current accounts may go below zero, up to an agreed overdraft limit. Savings accounts cannot.
- **Interest:** savings accounts can earn interest, recorded separately in the history.
- **Money transfers:** transfer money between accounts. Each account type applies its own withdrawal rules, and a failed transfer changes nothing.
- **Transaction history:** type, amount, balance after the transaction and timestamp.
- **PIN management:** change a PIN with confirmation and format checks.
- **Friendly error handling:** invalid input never crashes the application.

## OOP Concepts Demonstrated

- **Encapsulation:** fields such as the balance and PIN are `private` and only changed through methods that enforce the rules. The transaction history is returned as a read-only view.
- **Inheritance:** `SavingsAccount` and `CurrentAccount` extend `Account` and reuse its shared behaviour.
- **Polymorphism:**
  - *Overriding:* `CurrentAccount` overrides `withdraw` to allow an overdraft, and subclasses override `toString` and `getAccountType`.
  - *Overloading:* `deposit(amount)` and `deposit(amount, type)`, and `withdraw(amount)` and `withdraw(amount, type)`.
- **Abstraction:** `Account` is an abstract class with an abstract `getAccountType()` method, so only specific account types can be created.
- **Custom exception:** `InsufficientFundsException` is a checked exception that callers are forced to handle.
- **Enum:** `TransactionType` limits history entries to a fixed set of values.

## Technologies Used

- Java 8 compatible
- Java Collections Framework (`ArrayList`)
- Exception handling
- `Scanner` for console input
- `java.time` for timestamps
- IntelliJ IDEA

## Project Structure

```text
bank-atm-system/
|-- src/
|   |-- Main.java
|   |-- ATM.java
|   |-- Bank.java
|   |-- Account.java
|   |-- SavingsAccount.java
|   |-- CurrentAccount.java
|   |-- Transaction.java
|   |-- TransactionType.java
|   `-- InsufficientFundsException.java
|-- .gitignore
`-- README.md
```

| Class | Responsibility |
|---|---|
| `Main` | Creates the bank and its demo accounts, then starts the ATM |
| `ATM` | Menus, prompts and user input (the "screen") |
| `Bank` | Holds the accounts, finds them, checks logins and performs transfers |
| `Account` | Abstract parent: balance, PIN, history and the shared money rules |
| `SavingsAccount` | Adds an interest rate and interest payments |
| `CurrentAccount` | Adds an overdraft limit and overrides withdrawals |
| `Transaction` / `TransactionType` | One history entry and its allowed types |

## Getting Started

### Prerequisites

- JDK 8 or higher
- IntelliJ IDEA (optional)

### Run from IntelliJ IDEA

1. Clone the repository:

   ```
   git clone https://github.com/Dzunani-Shiburi05/bank-atm-system.git
   ```

2. Open the folder in IntelliJ IDEA.
3. Open `src/Main.java` and click **Run**.

### Run from the command line

From the project folder:

```
javac -d out src/*.java
java -cp out Main
```

## Demo Accounts

| Account Holder | Account Number | PIN | Type | Starting Balance |
|---|---:|---|---|---:|
| Thandi | 1001 | 1111 | Savings (5% interest) | R1000 |
| Sipho | 1002 | 2222 | Current (R500 overdraft) | R1000 |
| John | 1003 | 3333 | Savings (4% interest) | R2000 |

These are demonstration accounts created in `Main` for testing.

## Sample Session

Condensed output of logging in as account 1001, depositing R500, withdrawing R200, transferring R100 to account 1003 and viewing the history:

```text
Successful login!
Deposit successful!
New Balance: R1500.00
Withdrawal successful!
New Balance: R1300.00
Transfer successful!
Transferred: R100.00
New Balance: R1200.00

===== TRANSACTION HISTORY =====
DEPOSIT | R500.00 | Balance: R1500.00 | 2026-12-22 23:08:53
WITHDRAWAL | R200.00 | Balance: R1300.00 | 2026-12-22 23:08:53
TRANSFER_OUT | R100.00 | Balance: R1200.00 | 2026-12-22 23:08:53
```

## Design Notes

- `Account` enforces the money rules, `Bank` knows which accounts exist, and `ATM` only talks to the user. Keeping these jobs separate makes each class easier to understand and change.
- All balance changes pass through two methods, `increaseBalance` and `reduceBalance`, so every change is recorded in the history in one place.
- Transfers withdraw first and deposit second. If the withdrawal fails, nothing has been deposited, so no money is created or lost.
- Transaction types are validated so that, for example, a deposit can never be recorded as interest.

## Known Limitations

- Data is stored in memory only, so everything resets when the program closes.
- Accounts are created in `Main`; there is no "open an account" feature.
- Money is stored as `double`. Production banking software uses `BigDecimal` to avoid rounding errors.
- PINs are stored as plain text and are visible on screen while typing.
- After 3 failed login attempts the program exits, but accounts are not locked.

## Future Improvements

- Use `BigDecimal` for all money values.
- Save and load accounts from a file or database.
- Add JUnit tests for the account and transfer rules.
- Lock an account after repeated failed PIN attempts.
- Hash PINs instead of storing them as plain text.
- Show the other account's number in transfer history entries.

## Author

**Dzunani Shiburi**

GitHub: [Dzunani-Shiburi05](https://github.com/Dzunani-Shiburi05)
