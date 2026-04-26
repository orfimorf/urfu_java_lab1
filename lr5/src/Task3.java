import java.util.Arrays;
import java.util.stream.IntStream;

public class Task3 {

    public static int[] getCommonElements(int[] arr1, int[] arr2) {
        return Arrays.stream(arr1)
                .filter(n -> IntStream.of(arr2).anyMatch(m -> m == n))
                .toArray();
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};
        int[] result = getCommonElements(arr1, arr2);

        System.out.println("Массив 1: " + Arrays.toString(arr1));
        System.out.println("Массив 2: " + Arrays.toString(arr2));
        System.out.println("Общие элементы: " + Arrays.toString(result));
    }
}
