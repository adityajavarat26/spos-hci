import java.util.concurrent.Semaphore;

class ProducerConsumer {
    static int item = 0;
    static Semaphore mutex = new Semaphore(1);
    static Semaphore empty = new Semaphore(5);
    static Semaphore full = new Semaphore(0);

    static class Producer extends Thread {
        public void run() {
            try {
                while (true) {
                    empty.acquire();
                    mutex.acquire();

                    item++;
                    System.out.println("Producer produced item " + item);

                    mutex.release();
                    full.release();
                    Thread.sleep(500);
                }
            } catch (Exception e) {}
        }
    }

    static class Consumer extends Thread {
        public void run() {
            try {
                while (true) {
                    full.acquire();
                    mutex.acquire();

                    System.out.println("Consumer consumed item " + item);
                    item--;

                    mutex.release();
                    empty.release();
                    Thread.sleep(500);
                }
            } catch (Exception e) {}
        }
    }

    public static void main(String[] args) {
        Producer p = new Producer();
        Consumer c = new Consumer();
        p.start();
        c.start();
    }
}

