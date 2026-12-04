import java.util.ArrayList;
import java.util.List;

abstract class Payment {
    protected String orderId;
    protected double amount;

    public Payment(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    public abstract void processPayment();

    public void processPayment(double amount) {
        if (validateAmount(amount)) {
            this.amount = amount;
            processPayment();
        }
    }

    public void processPayment(double amount, String transactionRef) {
        if (validateAmount(amount)) {
            this.amount = amount;
            System.out.println("Transaction Ref: " + transactionRef);
            processPayment();
        }
    }

    protected boolean validateAmount(double amt) {
        if (amt <= 0) {
            System.out.println("Order " + orderId + ": Invalid payment amount (" + amt + ")");
            return false;
        }
        return true;
    }
}

class CreditCardPayment extends Payment {
    private String cardNumber;

    public CreditCardPayment(String orderId, double amount, String cardNumber) {
        super(orderId, amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        if (!validateAmount(amount)) return;
        System.out.println("Order " + orderId + ": Paid " + amount + " via Credit Card (" + cardNumber + ")");
    }
}

class UPIPayment extends Payment {
    private String upiId;

    public UPIPayment(String orderId, double amount, String upiId) {
        super(orderId, amount);
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        if (!validateAmount(amount)) return;
        System.out.println("Order " + orderId + ": Paid " + amount + " via UPI (" + upiId + ")");
    }
}

class NetBankingPayment extends Payment {
    private String bankName;

    public NetBankingPayment(String orderId, double amount, String bankName) {
        super(orderId, amount);
        this.bankName = bankName;
    }

    @Override
    public void processPayment() {
        if (!validateAmount(amount)) return;
        System.out.println("Order " + orderId + ": Paid " + amount + " via NetBanking (" + bankName + ")");
    }
}

public class CS3P10 {
    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();
        payments.add(new CreditCardPayment("ORD101", 2500.0, "XXXX-1234"));
        payments.add(new UPIPayment("ORD102", 850.0, "aamir@upi"));
        payments.add(new NetBankingPayment("ORD103", 12000.0, "HDFC Bank"));
        payments.add(new UPIPayment("ORD104", -50.0, "sara@upi"));

        System.out.println("--- Transaction Summary ---");
        for (Payment p : payments) {
            p.processPayment();
        }

        System.out.println("--- Overloaded Payment Call ---");
        payments.get(0).processPayment(3000.0, "TXN998877");
    }
}
