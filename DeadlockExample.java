public class DeadlockExample {

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> lockOrder(lock1, lock2), "Thread-1");
        Thread t2 = new Thread(() -> lockOrder(lock2, lock1), "Thread-2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }

    private static void lockOrder(Object first, Object second) {
        try {
            synchronized (first) {
                System.out.println(Thread.currentThread().getName() + " взял 1-й лок");

                Thread.sleep(100);

                synchronized (second) {
                    System.out.println(Thread.currentThread().getName() + " взял 2-й лок");
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}