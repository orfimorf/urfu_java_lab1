import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;

public class Task5 {

    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(0, "red");
        map.put(1, "blue");
        map.put(2, "green");
        map.put(3, "yellow");
        map.put(4, "orange");
        map.put(5, "purple");
        map.put(6, "white");
        map.put(7, "black");
        map.put(8, "violet");
        map.put(9, "indigo");

        System.out.println("Содержимое HashMap:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("\nСтроки с ключом > 5:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getKey() > 5) {
                System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
            }
        }

        System.out.print("\nСтроки с ключом = 0 (через запятую): ");
        StringJoiner sj = new StringJoiner(", ");
        if (map.containsKey(0)) {
            sj.add(map.get(0));
        }
        System.out.println(sj);

        long product = 1;
        boolean found = false;
        System.out.println("\nКлючи, где длина строки > 5:");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            if (entry.getValue().length() > 5) {
                System.out.println("  ключ=" + entry.getKey() + ", строка=\"" + entry.getValue() + "\", длина=" + entry.getValue().length());
                product *= entry.getKey();
                found = true;
            }
        }
        if (found) {
            System.out.println("Произведение ключей: " + product);
        } else {
            System.out.println("Строк с длиной > 5 не найдено.");
        }
    }
}
