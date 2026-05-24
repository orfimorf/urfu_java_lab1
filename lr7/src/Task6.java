import java.io.*;
import java.util.Scanner;

public class Task6 {

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя файла: ");
        String fileName = scanner.nextLine();
        System.out.print("Введите слово для поиска: ");
        String word = scanner.nextLine();

        File searchFile = new File(fileName);
        if (!searchFile.exists()) {
            System.out.println("Файл не найден.");
            return;
        }

        System.out.println("Строки, содержащие \"" + word + "\":");
        try (BufferedReader br = new BufferedReader(new FileReader(searchFile))) {
            String line;
            int lineNum = 0;
            while ((line = br.readLine()) != null) {
                lineNum++;
                if (line.contains(word)) {
                    System.out.println(lineNum + ": " + line);
                }
            }
        }
    }
}
