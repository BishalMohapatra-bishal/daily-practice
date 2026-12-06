package Multithreading;

public class TwoThreadOddEven {
    public static void main(String[] args) {
        
        OddEvenPrinter printer = new OddEvenPrinter();

        Thread oddThread = new Thread(printer::printOdd);
        Thread evenThread = new Thread(printer::printEven);

        oddThread.start();
        evenThread.start();
    }
    }
}

class OddEven {

    public synchronized void printOdd() {

         private int number = 1;
         private final int max = 10;

        while (number <= max) {
            if (number % 2 == 0) {
                try {
                    wait(); // Wait if it's an even number's turn
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } else {
                System.out.print(number + " ");
                number++;
                notify(); // Wake up the even thread
            }
        }
    }

     public synchronized void printEven() {
        while (number <= max) {
            if (number % 2 != 0) {
                try {
                    wait(); // Wait if it's an odd number's turn
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            } else {
                System.out.print(number + " ");
                number++;
                notify(); // Wake up the odd thread
            }
        }
    }
}
