import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task8 {

    public static List<String> getStringsLongerThan(List<String> strings, int minLength) {
        return strings.stream()
                .filter(s -> s.length() > minLength)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("Hi", "Hello", "Hey", "Good morning", "Bye", "OK");
        int minLength = 3;
        List<String> result = getStringsLongerThan(strings, minLength);

        System.out.println("Исходный список: " + strings);
        System.out.println("Минимальная длина: " + minLength);
        System.out.println("Результат: " + result);
    }
}
