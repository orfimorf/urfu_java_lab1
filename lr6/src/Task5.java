import java.util.Arrays;

public class Task5 {

    public static void main(String[] args) throws InterruptedException {
        int[] array = {3, 7, 2, 9, 1, 15, 4, 8, 12, 6, 11, 5, 14, 10, 13, 0};
        int cores = Runtime.getRuntime().availableProcessors();
        System.out.println("Количество ядер: " + cores);
        System.out.println("Массив: " + Arrays.toString(array));

        int result = findMax(array, cores);
        System.out.println("Максимальный элемент: " + result);
    }

    public static int findMax(int[] array, int threadCount) throws InterruptedException {
        int[] results = new int[threadCount];
        Thread[] threads = new Thread[threadCount];
        int chunkSize = (int) Math.ceil((double) array.length / threadCount);

        for (int i = 0; i < threadCount; i++) {
            final int start = i * chunkSize;
            final int end = Math.min(start + chunkSize, array.length);
            final int index = i;

            if (start >= array.length) {
                results[index] = Integer.MIN_VALUE;
                continue;
            }

            threads[i] = new Thread(() -> {
                int max = array[start];
                for (int j = start + 1; j < end; j++) {
                    if (array[j] > max) {
                        max = array[j];
                    }
                }
                results[index] = max;
            });
            threads[i].start();
        }

        for (Thread t : threads) {
            if (t != null) t.join();
        }

        int max = results[0];
        for (int i = 1; i < results.length; i++) {
            if (results[i] > max) {
                max = results[i];
            }
        }
        return max;
    }
}
