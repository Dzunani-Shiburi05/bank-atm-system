
public class Main {
    public static void main(String[] args) {


        Account account = new Account(12345, "John", "0123", 1000.00);


        account.deposit(500.00);
        System.out.println("Current balance: " + account.getBalance());


        System.out.println("Correct PIN: " + account.isPinCorrect("0123"));
        System.out.println("Wrong PIN: " + account.isPinCorrect("1550"));




        try {
            account.deposit(-50);
            System.out.println(account);
        }catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Still running");

    }
}
