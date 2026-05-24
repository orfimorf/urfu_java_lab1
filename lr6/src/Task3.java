public class Task3 {

    private static int number = 1;
    private static final Object lock = new Object();

    public static void main(String[] args) throws InterruptedException {
        Thread oddThread = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (number <= 10 && number % 2 == 0) {
                        try { lock.wait(); } catch (InterruptedException e) { return; }
                    }
                    if (number > 10) break;
                    System.out.println("Нечетный поток: " + number);
                    number++;
                    lock.notifyAll();
                }
            }
        });

        Thread evenThread = new Thread(() -> {
            while (true) {
                synchronized (lock) {
                    while (number <= 10 && number % 2 != 0) {
                        try { lock.wait(); } catch (InterruptedException e) { return; }
                    }
                    if (number > 10) break;
                    System.out.println("Четный поток:   " + number);
                    number++;
                    lock.notifyAll();
                }
            }
        });

        oddThread.start();
        evenThread.start();
        oddThread.join();
        evenThread.join();

        System.out.println("Оба потока завершены.");
    }
}
