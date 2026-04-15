public class DeadlockExample {

    public static void run() {
        Object lock1 = new Object();
        Object lock2 = new Object();

        Thread t1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Thread 1: lock1");
                try { Thread.sleep(100); } catch (InterruptedException e) {
                    System.out.println("Поток прерван");
                    Thread.currentThread().interrupt();}

                synchronized (lock2) {
                    System.out.println("Thread 1: lock2");
                }
            }
        });

        Thread t2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Thread 2: lock2");
                try { Thread.sleep(100); } catch (InterruptedException e) {
                    System.out.println("Поток прерван");
                    Thread.currentThread().interrupt();
                }

                synchronized (lock1) {
                    System.out.println("Thread 2: lock1");
                }
            }
        });

        System.out.println("Запуск Deadlock...");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}