
# ATM Banking System

A Java-based ATM Banking System developed to practise and demonstrate Object-Oriented Programming (OOP) concepts. The application simulates basic banking operations, allowing users to manage accounts, perform transactions and transfer money between accounts.

## Features

- **Account Management:** Create and manage savings and current accounts.
- **User Authentication:** Log in using an account number and a four-digit PIN.
- **Balance Enquiry:** View the current account balance.
- **Deposits:** Deposit money into an account.
- **Withdrawals:** Withdraw money with account-specific rules.
- **Overdraft Facility:** Current accounts support withdrawals beyond the available balance, subject to an overdraft limit.
- **Money Transfers:** Transfer money between registered accounts.
- **Transaction History:** View recorded transactions, including transaction types, amounts, timestamps and balances after each transaction.
- **PIN Management:** Change an account's PIN.

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Exception Handling
- IntelliJ IDEA

## OOP Concepts Demonstrated

- **Encapsulation:** Account information and balances are protected using private fields and controlled methods.
- **Inheritance:** SavingsAccount and CurrentAccount inherit common functionality from the Account class.
- **Polymorphism:** Different account types implement their own withdrawal rules.
- **Abstraction:** The Account class defines common behaviour for different account types.

## Project Structure

```text
Banking/
├── Account.java
├── SavingsAccount.java
├── CurrentAccount.java
├── Bank.java
├── ATM.java
├── Transaction.java
├── TransactionType.java
├── InsufficientFundsException.java
└── Main.java
```

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- IntelliJ IDEA or another Java IDE

### Running the Application

1. Clone the repository:

   `git clone https://github.com/Dzunani-Shiburi05/bank-atm-system.git`

2. Open the project in your preferred Java IDE.
3. Compile the Java files.
4. Run `Main.java`.

## Sample Test Accounts

| Account Holder | Account Number | PIN | Account Type |
|---|---:|---|---|
| Thandi | 1001 | 1111 | Savings |
| Sipho | 1002 | 2222 | Current |
| John | 1003 | 3333 | Savings |

*These are demonstration accounts created for testing purposes.*

## Future Improvements

- Persistent data storage using a database.
- Improved user interface.
- More advanced account security.
- Automated unit testing.

## Author

**Dzunani Shiburi**

GitHub: [Dzunani-Shiburi05](https://github.com/Dzunani-Shiburi05)
