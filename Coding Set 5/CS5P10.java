class NumberWorker extends Thread {
    public NumberWorker(String name) {
        super(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + ": " + i);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class CS5P10 {
    public static void main(String[] args) {
        NumberWorker t1 = new NumberWorker("Thread1");
        NumberWorker t2 = new NumberWorker("Thread2");
        NumberWorker t3 = new NumberWorker("Thread3");

        try {
            t1.start();
            t1.join();

            t2.start();
            t2.join();

            t3.start();
            t3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("All threads have completed execution.");
    }
}
