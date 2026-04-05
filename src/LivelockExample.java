public class LivelockExample {
    static class Worker {
        boolean active = true;

        void work(Worker other) {
            while (active) {
                if (other.active) {
                    System.out.println(Thread.currentThread().getName() + " уступает");
                    try { Thread.sleep(50); } catch (InterruptedException e) {}
                    continue;
                }
                System.out.println(Thread.currentThread().getName() + " работает");
                active = false;
            }
        }
    }

    public static void main(String[] args) {
        Worker w1 = new Worker();
        Worker w2 = new Worker();

        new Thread(() -> w1.work(w2), "Поток 1").start();
        new Thread(() -> w2.work(w1), "Поток 2").start();
    }
}