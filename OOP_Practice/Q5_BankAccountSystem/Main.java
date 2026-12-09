package OOP_Practice.Q5_BankAccountSystem;
//Concepts: Encapsulation, data hiding, validation.
class BankAccount {
    private int accountNumber;
    private String holderName;
    private int balance;

    BankAccount(int accountNumber, String holderName, int balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        if (balance < 0) {
            System.out.println("balance cannot be negative");
            this.balance = 0;
        } else
            this.balance = balance;
    }

    public void deposit(int amt) {
        if (amt <= 0) {
            System.out.println("Inavlid amount,amount should be positive");
            return;
        }
        balance += amt;
        System.out.println("deposited rupees " + amt);
    }

    public void withdraw(int amt) {
        if (amt <= 0) {
            System.out.println("Inavlid amount,amount should be positive");
            return;
        }
        if (amt > balance) {
            System.out.println("Inavlid amount,amount should be less than or equal to balance");
            return;
        }
        balance -= amt;
        System.out.println("withdrawed rupees " + amt);
    }

    public int getBalance() {
        return balance;
    }

    public void display() {
        System.out.println("holdername: " + holderName + "  accountNumber: " + accountNumber + "  balance: " + balance);
    }
}

public class Main {
    public static void main(String args[]) {
        BankAccount b1 = new BankAccount(20, "Sid", 0);

        b1.deposit(2000);
        b1.deposit(-500);
        b1.deposit(0);

        b1.withdraw(500);
        b1.withdraw(3000);
        b1.withdraw(-500);
        b1.withdraw(0);

        System.out.println(b1.getBalance());
    }

}
