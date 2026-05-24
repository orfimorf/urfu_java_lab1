import java.util.Arrays;

public class Task6 {

    public static void main(String[] args) throws InterruptedException {
        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16};
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Количество ядер: " + cores);
        System.out.println("Массив: " + Arrays.toString(array));

        long result = parallelSum(array, cores);
        System.out.println("Сумма элементов: " + result);
    }

    public static long parallelSum(int[] array, int threadCount) throws InterruptedException {
        long[] results = new long[threadCount];
        Thread[] threads = new Thread[threadCount];
        int chunkSize = (int) Math.ceil((double) array.length / threadCount);

        for (int i = 0; i < threadCount; i++) {
            final int start = i * chunkSize;
            final int end = Math.min(start + chunkSize, array.length);
            final int index = i;

            if (start >= array.length) {
                results[index] = 0;
                continue;
            }

            threads[i] = new Thread(() -> {
                long sum = 0;
                for (int j = start; j < end; j++) {
                    sum += array[j];
                }
                results[index] = sum;
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            if (t != null) t.join();
        }

        long total = 0;
        for (long r : results) {
            total += r;
        }
        return total;
    }
}
