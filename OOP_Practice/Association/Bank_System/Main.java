package OOP_Practice.Association.Bank_System;

class BankAccount {
    private int accountNumber;
    private double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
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
}

class Customer {
    private int customer_id;
    private String customer_name;
    private BankAccount b;

    Customer(int customer_id, String customer_name, BankAccount b) {
        this.customer_id = customer_id;
        this.customer_name = customer_name;
        this.b = b;
    }

    public void displayDetails() {
        System.out.println("Customer Name: " + customer_name);
        System.out.println("Customer ID: " + customer_id);
        System.out.println("Account Number: " + b.getAccountNumber());
        System.out.println("Balance: " + b.getBalance());
    }
}

public class Main {
    public static void main(String[] args) {
        BankAccount b = new BankAccount(10, 5000);
        Customer c = new Customer(5, "Sid", b);
        b.deposit(2000);
        b.withdraw(1000);
        c.displayDetails();
    }
}
