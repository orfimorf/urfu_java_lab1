import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task4 {

    public static List<String> getCapitalizedStrings(List<String> strings) {
        return strings.stream()
                .filter(s -> !s.isEmpty() && Character.isUpperCase(s.charAt(0)))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("Hello", "world", "Java", "stream", "API", "lambda");
        List<String> result = getCapitalizedStrings(strings);

        System.out.println("Исходный список: " + strings);
        System.out.println("С большой буквы: " + result);
    }
}
