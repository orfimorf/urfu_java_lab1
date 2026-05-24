import java.io.*;
import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите текст для записи в файл: ");
        String data = scanner.nextLine();

        File file = new File("console_input.txt");

        // Запись введённых данных в файл через BufferedWriter
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(data);
            System.out.println("Данные записаны в файл: " + file.getName());
        }

        // Чтение из файла
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            System.out.println("Содержимое файла:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }

        file.delete();
        System.out.println("Файл удален.");
    }
}
