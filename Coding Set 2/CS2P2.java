class BankAccount {
    private int accountNo;
    private String name;
    private double balance;

    BankAccount(int a, String n) {
        accountNo = a;
        name = n;
        balance = 0;
    }

    BankAccount(int a, String n, double b) {
        accountNo = a;
        name = n;
        balance = b;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        } else {
            System.out.println("Invalid amount");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        }
    }

    public void displayBalance() {
        System.out.println("Account Number: " + accountNo);
        System.out.println("Account Holder: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class CS2P2 {
    public static void main(String[] args) {
        BankAccount a1 = new BankAccount(1001, "Aamir");
        BankAccount a2 = new BankAccount(1002, "Sara", 5000);

        a1.deposit(2000);
        a2.withdraw(1500);

        System.out.println("\nAccount 1 Details:");
        a1.displayBalance();

        System.out.println("\nAccount 2 Details:");
        a2.displayBalance();
    }
}
