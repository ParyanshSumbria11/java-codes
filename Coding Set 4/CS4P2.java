interface Payment {
    void makePayment(double amount);
    void generateReceipt();
}

class CreditCardPayment implements Payment {
    private String cardNumber;
    private double lastAmount;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Processing Credit Card payment of " + amount + " using card " + cardNumber);
    }

    @Override
    public void generateReceipt() {
        System.out.println("Credit Card Receipt: Paid " + lastAmount + " | Card: " + cardNumber);
    }
}

class UPIPayment implements Payment {
    private String upiId;
    private double lastAmount;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Processing UPI payment of " + amount + " via " + upiId);
    }

    @Override
    public void generateReceipt() {
        System.out.println("UPI Receipt: Paid " + lastAmount + " | UPI ID: " + upiId);
    }
}

class CashPayment implements Payment {
    private double lastAmount;

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Received Cash payment of " + amount);
    }

    @Override
    public void generateReceipt() {
        System.out.println("Cash Receipt: Paid " + lastAmount + " in Cash");
    }
}

public class CS4P2 {
    public static void main(String[] args) {
        Payment payment;

        payment = new CreditCardPayment("XXXX-5678");
        payment.makePayment(2500.0);
        payment.generateReceipt();

        System.out.println();

        payment = new UPIPayment("aamir@upi");
        payment.makePayment(1200.0);
        payment.generateReceipt();

        System.out.println();

        payment = new CashPayment();
        payment.makePayment(500.0);
        payment.generateReceipt();
    }
}
