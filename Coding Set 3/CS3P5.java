class Account {
    protected String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountNumber + " Deposited: " + amount + " | New Balance: " + balance);
        }
    }

    public void deposit(double amount, String description) {
        if (amount > 0) {
            balance += amount;
            System.out.println(accountNumber + " Deposited: " + amount + " (" + description + ") | New Balance: " + balance);
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println(accountNumber + " Withdrawn: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println(accountNumber + " Withdrawal rejected.");
        }
    }

    public double calculateInterest() {
        return 0.0;
    }
}

class SavingsAccount extends Account {
    private double interestRate;
    private static final double MIN_BALANCE = 1000.0;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance - amount) >= MIN_BALANCE) {
            balance -= amount;
            System.out.println(accountNumber + " Savings Withdrawn: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println(accountNumber + " Savings Withdrawal rejected: Minimum balance of " + MIN_BALANCE + " required.");
        }
    }

    @Override
    public double calculateInterest() {
        return balance * (interestRate / 100.0);
    }
}

class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && (balance + overdraftLimit) >= amount) {
            balance -= amount;
            System.out.println(accountNumber + " Current Withdrawn: " + amount + " | New Balance: " + balance);
        } else {
            System.out.println(accountNumber + " Current Withdrawal rejected: Exceeds overdraft limit.");
        }
    }
}

public class CS3P5 {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("SAV101", 5000.0, 4.5),
            new CurrentAccount("CUR202", 3000.0, 2000.0)
        };

        accounts[0].deposit(1500.0, "Salary");
        accounts[0].withdraw(6000.0);
        accounts[0].withdraw(4000.0);
        System.out.println("Savings Interest: " + accounts[0].calculateInterest());

        System.out.println();

        accounts[1].deposit(1000.0);
        accounts[1].withdraw(5500.0);
        accounts[1].withdraw(7000.0);
    }
}
