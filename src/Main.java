
    public class Main {

        public static void main(String[] args) {

            Bank bank = new Bank();

            bank.addAccount(new SavingsAccount(1001, "Thandi", "1111", 1000, 0.05));
            bank.addAccount(new CurrentAccount(1002, "Sipho", "2222", 1000, 500));
            bank.addAccount(new SavingsAccount(1003, "John", "3333", 2000, 0.04));

            new ATM(bank).start();
        }
    }
