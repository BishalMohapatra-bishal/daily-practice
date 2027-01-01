public class OddEvenPrinter {
    private int current = 1;
    private final int max;
    private final Object lock = new Object();

    public OddEvenPrinter(int max) {
        this.max = max;
    }

    public void printOdd() {
        synchronized (lock) {
            while (current <= max) {
                while (current % 2 == 0) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                if (current <= max) {
                    System.out.println(Thread.currentThread().getName() + " : " + current++);
                    lock.notifyAll();
                }
            }
        }
    }
    

    public void printEven() {
        synchronized (lock) {
            while (current <= max) {
                while (current % 2 != 0) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                if (current <= max) {
                    System.out.println(Thread.currentThread().getName() + " : " + current++);
                    lock.notifyAll();
                }
            }
        }
    }
    public static void main(String[] args) throws InterruptedException {
        OddEvenPrinter printer = new OddEvenPrinter(10);

        Thread oddThread = new Thread(printer::printOdd, "OddThread");
        Thread evenThread = new Thread(printer::printEven, "EvenThread");

        oddThread.start();
        evenThread.start();

        oddThread.join();
        evenThread.join();
    }
}
