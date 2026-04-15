public class LivelockExample {

    static class Worker {
        private final String name;
        private boolean active = true;

        Worker(String name) {
            this.name = name;
        }

        public boolean isActive() {
            return active;
        }

        public void giveUp() {
            active = false;
        }

        public void workWith(Worker other) {
            while (!Thread.currentThread().isInterrupted()) {

                if (this.active) {
                    System.out.println(name + ": пытаюсь работать с " + other.name);

                    if (other.isActive()) {
                        System.out.println(name + ": уступаю " + other.name);
                        this.giveUp();
                    }
                }

                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Worker w1 = new Worker("Worker-1");
        Worker w2 = new Worker("Worker-2");

        Thread t1 = new Thread(() -> w1.workWith(w2), "Thread-1");
        Thread t2 = new Thread(() -> w2.workWith(w1), "Thread-2");

        t1.start();
        t2.start();

        Thread.sleep(1000);

        t1.interrupt();
        t2.interrupt();

        t1.join();
        t2.join();
    }
}