import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task7 {

    public static List<Integer> getDivisibleBy(List<Integer> numbers, int divisor) {
        return numbers.stream()
                .filter(n -> n % divisor == 0)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40);
        int divisor = 10;
        List<Integer> result = getDivisibleBy(numbers, divisor);

        System.out.println("Исходный список: " + numbers);
        System.out.println("Делитель: " + divisor);
        System.out.println("Результат: " + result);
    }
}
