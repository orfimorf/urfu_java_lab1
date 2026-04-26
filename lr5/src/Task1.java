import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Task1 {

    // Пример 1: Четные числа из массива
    public static int[] getEvenNumbers(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .toArray();
    }

    // Пример 2: Общие элементы двух массивов
    public static int[] getCommonElements(int[] arr1, int[] arr2) {
        return Arrays.stream(arr1)
                .filter(n -> IntStream.of(arr2).anyMatch(m -> m == n))
                .toArray();
    }

    // Пример 3: Строки, начинающиеся с большой буквы
    public static List<String> getCapitalizedStrings(List<String> strings) {
        return strings.stream()
                .filter(s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0)))
                .collect(Collectors.toList());
    }

    // Пример 4: Квадраты чисел
    public static List<Integer> getSquares(List<Integer> numbers) {
        return numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        // Пример 1
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        System.out.println("Пример 1: Четные числа");
        System.out.println("Вход: " + Arrays.toString(numbers));
        System.out.println("Результат: " + Arrays.toString(getEvenNumbers(numbers)));
        System.out.println();

        // Пример 2
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {3, 4, 5, 6, 7};
        System.out.println("Пример 2: Общие элементы");
        System.out.println("Массив 1: " + Arrays.toString(arr1));
        System.out.println("Массив 2: " + Arrays.toString(arr2));
        System.out.println("Результат: " + Arrays.toString(getCommonElements(arr1, arr2)));
        System.out.println();

        // Пример 3
        List<String> strings = Arrays.asList("Hello", "world", "Java", "stream", "API");
        System.out.println("Пример 3: Строки с большой буквы");
        System.out.println("Вход: " + strings);
        System.out.println("Результат: " + getCapitalizedStrings(strings));
        System.out.println();

        // Пример 4
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("Пример 4: Квадраты чисел");
        System.out.println("Вход: " + nums);
        System.out.println("Результат: " + getSquares(nums));
    }
}
