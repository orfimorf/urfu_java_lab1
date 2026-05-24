import java.io.*;
import java.util.Scanner;

public class Task7 {

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите название файла: ");
        String fileName = scanner.nextLine();

        System.out.print("Введите текст для записи: ");
        String text = scanner.nextLine();

        File file = new File(fileName);
        try (FileWriter fw = new FileWriter(file)) {
            fw.write(text);
        }

        System.out.println("Записано в файл \"" + fileName + "\": " + text.length() + " символов");

        file.delete();
    }
}
