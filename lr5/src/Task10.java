import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task10 {

    public static List<String> getLettersOnlyStrings(List<String> strings) {
        return strings.stream()
                .filter(s -> s.matches("[a-zA-Zа-яА-ЯёЁ]+"))
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<String> strings = Arrays.asList("Hello", "World123", "Java", "Stream2", "API", "test!", "Привет");
        List<String> result = getLettersOnlyStrings(strings);

        System.out.println("Исходный список: " + strings);
        System.out.println("Только буквы:    " + result);
    }
}
