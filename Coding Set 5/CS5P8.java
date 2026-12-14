class BankAccount {
    private double balance = 10000.0;

    public synchronized void withdraw(String threadName, double amount) {
        System.out.println(threadName + " attempting to withdraw: " + amount);
        if (balance >= amount) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            balance -= amount;
            System.out.println(threadName + " completed withdrawal of " + amount + ". Remaining balance: " + balance);
        } else {
            System.out.println(threadName + " withdrawal failed: Insufficient balance (" + balance + ").");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class CS5P8 {
    public static void main(String[] args) {
        BankAccount sharedAccount = new BankAccount();

        Thread t1 = new Thread(() -> sharedAccount.withdraw("Thread-1", 7000.0));
        Thread t2 = new Thread(() -> sharedAccount.withdraw("Thread-2", 7000.0));

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Final Balance after both threads complete: " + sharedAccount.getBalance());
    }
}
