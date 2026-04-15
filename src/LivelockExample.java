public class LivelockExample {

    static class Worker {
        private final String name;
        private boolean active = true;

        public Worker(String name) {
            this.name = name;
        }

        public void work(Worker other) {
            while (active) {
                if (other.active) {
                    System.out.printf("%s: уступаю %s%n", name, other.name);
                    continue;
                }
                System.out.printf("%s: работаю%n", name);
                active = false;
            }
        }
    }

    public static void run() {
        Worker w1 = new Worker("Worker 1");
        Worker w2 = new Worker("Worker 2");

        System.out.println("Запуск Livelock...");
        new Thread(() -> w1.work(w2)).start();
        new Thread(() -> w2.work(w1)).start();
    }
}