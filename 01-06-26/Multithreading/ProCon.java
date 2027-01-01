package Multithreading;

import java.util.LinkedList;
import java.util.Queue;

public class ProCon {
    public static void main(String[] args) {
        
    }
}

class PC {
    private final Queue<Integer> queue = new LinkedList<>();
    // private final int capacity;


    public void producer() {

    }


    public void consumer() {

    }
}

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

class BoundedBuffer<T> {
    private final Queue<T> queue = new LinkedList<>();
    private final int capacity;
    
    // Lock and separate conditions for producers and consumers
    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public BoundedBuffer(int capacity) {
        this.capacity = capacity;
    }

    public void produce(T item) throws InterruptedException {
        lock.lock();
        try {
            // Always use a 'while' loop to guard against spurious wakeups
            while (queue.size() == capacity) {
                notFull.await(); // Release lock and wait until space is available
            }
            
            queue.add(item);
            System.out.println(Thread.currentThread().getName() + " produced: " + item + " | Buffer size: " + queue.size());
            
            // Signal a waiting consumer that an item is now available
            notEmpty.signal(); 
        } finally {
            lock.unlock(); // Always unlock in a finally block
        }
    }

    public T consume() throws InterruptedException {
        lock.lock();
        try {
            // Wait while the buffer is empty
            while (queue.isEmpty()) {
                notEmpty.await(); // Release lock and wait until an item is added
            }
            
            T item = queue.poll();
            System.out.println(Thread.currentThread().getName() + " consumed: " + item + " | Buffer size: " + queue.size());
            
            // Signal a waiting producer that space is now available
            notFull.signal(); 
            return item;
        } finally {
            lock.unlock();
        }
    }
}

public class ProducerConsumerTest {
    public static void main(String[] args) throws InterruptedException {
        BoundedBuffer<Integer> buffer = new BoundedBuffer<>(5);

        // Producer task
        Runnable producerTask = () -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    buffer.produce(i);
                    Thread.sleep(100); // Simulate work
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // Restore interrupted status
            }
        };

        // Consumer task
        Runnable consumerTask = () -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    buffer.consume();
                    Thread.sleep(250); // Simulate slower consumption
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        // Start 2 Producers
        Thread p1 = new Thread(producerTask, "Producer-1");
        Thread p2 = new Thread(producerTask, "Producer-2");
        p1.start();
        p2.start();

        // Start 3 Consumers
        Thread c1 = new Thread(consumerTask, "Consumer-1");
        Thread c2 = new Thread(consumerTask, "Consumer-2");
        Thread c3 = new Thread(consumerTask, "Consumer-3");
        c1.start();
        c2.start();
        c3.start();

        // Graceful shutdown: Wait for producers to finish
        p1.join();
        p2.join();
        
        // Give consumers a moment to drain the remaining buffer, then interrupt them
        Thread.sleep(2000);
        c1.interrupt();
        c2.interrupt();
        c3.interrupt();
        System.out.println("Execution finished cleanly.");
    }
}
