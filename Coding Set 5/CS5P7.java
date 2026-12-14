class EvenPrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 2; i <= 20; i += 2) {
            System.out.println(Thread.currentThread().getName() + " (Even): " + i);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

class OddPrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 20; i += 2) {
            System.out.println(Thread.currentThread().getName() + " (Odd): " + i);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class CS5P7 {
    public static void main(String[] args) {
        Thread evenThread = new Thread(new EvenPrinter(), "EvenThread");
        Thread oddThread = new Thread(new OddPrinter(), "OddThread");

        evenThread.start();
        oddThread.start();
    }
}
