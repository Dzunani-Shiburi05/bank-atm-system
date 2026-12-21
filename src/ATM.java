
import java.util.Scanner;

public class ATM {

    private Bank bank;
    private Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        int attempts = 0;
        Account loggedInAccount = null;

        while (attempts < 3) {

            try {
                System.out.println("Enter Account Number:");
                int accountNumber = Integer.parseInt(scanner.nextLine());

                System.out.println("Enter PIN:");
                String pin = scanner.nextLine();

                loggedInAccount = bank.login(accountNumber, pin);

                if (loggedInAccount != null) {
                    System.out.println("Successful login!");
                    break;
                } else {
                    System.out.println("Login unsuccessful. Try again.");
                    attempts++;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid account number. Please enter numbers only.");
                attempts++;
            }
        }

        if (loggedInAccount == null) {
            System.out.println("Too many failed attempts.");
            return;
        }


    }
}
