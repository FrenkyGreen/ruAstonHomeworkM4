public class AlternatingThreads {

    public static void run() {
        Object lock = new Object();
        boolean[] turnOne = {true}; // обёртка для изменения внутри lambda

        Thread t1 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (!turnOne[0]) {
                        try { lock.wait(); } catch (InterruptedException e) {
                            System.out.println("Поток прерван");
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print("1");
                    turnOne[0] = false;
                    lock.notifyAll();
                }
            }
        });

        Thread t2 = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (turnOne[0]) {
                        try { lock.wait(); } catch (InterruptedException e) {
                            System.out.println("Поток прерван");
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print("2");
                    turnOne[0] = true;
                    lock.notifyAll();
                }
            }
        });

        System.out.println("Запуск чередования потоков...");
        t1.start();
        t2.start();
    }
}