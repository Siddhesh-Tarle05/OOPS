package OOP_Practice.Q9_Payment_Processing_System;

class Payment {
    public void pay(double amount) {
        System.out.println("paid" + amount);
    }
}

class UPIPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("paid" + amount + " using UPI");
    }
}

class CardPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("paid" + amount + " using Card");
    }
}

class CashPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("paid" + amount + " using Cash");
    }
}

public class Main {
    public static void main(String[] args) {
        Payment[] payments = {
                new UPIPayment(),
                new CardPayment(),
                new CashPayment()
        };
        for (Payment p : payments) {
            p.pay(400);
        }
    }
}
