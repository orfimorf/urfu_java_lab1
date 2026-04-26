import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task9 {

    public static List<Integer> getNumbersGreaterThan(List<Integer> numbers, int threshold) {
        return numbers.stream()
                .filter(n -> n > threshold)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 10, 15, 20, 25, 30);
        int threshold = 15;
        List<Integer> result = getNumbersGreaterThan(numbers, threshold);

        System.out.println("Исходный список: " + numbers);
        System.out.println("Порог: " + threshold);
        System.out.println("Результат: " + result);
    }
}
