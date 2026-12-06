class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new Exception("Insufficient balance for withdrawal of " + amount);
        }
        balance -= amount;
        System.out.println("Account " + accountNumber + ": Withdrawn " + amount + " | Remaining Balance: " + balance);
    }
}

public class CS4P8 {
    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC1001", 5000.0);

        double[] testWithdrawals = {2000.0, 4000.0, -500.0};

        for (double amt : testWithdrawals) {
            try {
                account.withdraw(amt);
            } catch (Exception e) {
                System.out.println("Transaction Failed: " + e.getMessage());
            } finally {
                System.out.println("Transaction attempt finished.");
            }
        }
    }
}
