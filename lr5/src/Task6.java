import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task6 {

    public static List<String> getStringsContaining(List<String> strings, String substring) {
        return strings.stream()
                .filter(s -> s.contains(substring))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("Hello World", "Java Stream", "Hello Java", "Stream API", "World Cup");
        String substring = "Java";
        List<String> result = getStringsContaining(strings, substring);

        System.out.println("Исходный список: " + strings);
        System.out.println("Подстрока: \"" + substring + "\"");
        System.out.println("Результат: " + result);
    }
}
