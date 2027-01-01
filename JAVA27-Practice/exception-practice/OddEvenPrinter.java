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
    }

    public void printEven() {
        if (max % 2 == 0) {
            System.out.println(max);
        }
    }

    public static void main(String[] args) {
        OddEvenPrinter printer = new OddEvenPrinter(10);
        
    }
}