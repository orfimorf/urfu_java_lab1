import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Task1 {

    public static void main(String[] args) throws InterruptedException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        Thread t1 = new Thread(() -> {
            long end = System.currentTimeMillis() + 10000;
            while (System.currentTimeMillis() < end) {
                System.out.println(Thread.currentThread().getName() + " - " + LocalTime.now().format(formatter));
                try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
            }
        }, "Поток-1");

        Thread t2 = new Thread(() -> {
            long end = System.currentTimeMillis() + 10000;
            while (System.currentTimeMillis() < end) {
                System.out.println(Thread.currentThread().getName() + " - " + LocalTime.now().format(formatter));
                try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
            }
        }, "Поток-2");

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Оба потока завершены.");
    }
}
