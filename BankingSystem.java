
import java.util.Scanner;

class BankAccount {
    private String name;
    private String accountNumber;
    private int balance;

    BankAccount(String name, String accountNumber, int balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    String getName() {
        return name;
    }

    int getBalance() {
        return balance;
    }

    void debit(int amount) {
        balance = balance - amount;
    }

    void credit(int amount) {
        balance = balance + amount;
    }
}

class UPI extends BankAccount {
    private String pin;

    UPI(String name, String acc, int balance, String pin) {
        super(name, acc, balance);
        this.pin = pin;
    }

    void transfer(UPI receiver, String enteredPin, int amount) {

        if (!pin.equals(enteredPin)) {
            System.out.println("UPI Transaction Failed");
            System.out.println("Reason: Invalid UPI PIN");
        }
        else if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else if (getBalance() < amount) {
            System.out.println("Insufficient Balance");
        }
        else {
            debit(amount);
            receiver.credit(amount);

            System.out.println("UPI Transaction Successful");
            System.out.println("Sender: " + getName());
            System.out.println("Receiver: " + receiver.getName());
            System.out.println("Transferred Amount: " + amount);
        }

        System.out.println("Sender Balance: " + getBalance());
        System.out.println("Receiver Balance: " + receiver.getBalance());
    }
}

public class BankingSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Sender Name:");
        String name1 = sc.nextLine();

        System.out.println("Enter Sender Account Number:");
        String acc1 = sc.nextLine();

        System.out.println("Enter Sender Balance:");
        int bal1 = sc.nextInt();

        System.out.println("Enter Sender PIN:");
        String pin1 = sc.next();

        sc.nextLine();

        System.out.println("Enter Receiver Name:");
        String name2 = sc.nextLine();

        System.out.println("Enter Receiver Account Number:");
        String acc2 = sc.nextLine();

        System.out.println("Enter Receiver Balance:");
        int bal2 = sc.nextInt();

        System.out.println("Enter Receiver PIN:");
        String pin2 = sc.next();

        System.out.println("Enter UPI PIN:");
        String enteredPin = sc.next();

        System.out.println("Enter Transfer Amount:");
        int amount = sc.nextInt();

        UPI sender = new UPI(name1, acc1, bal1, pin1);
        UPI receiver = new UPI(name2, acc2, bal2, pin2);

        sender.transfer(receiver, enteredPin, amount);

        sc.close();
    }
}
