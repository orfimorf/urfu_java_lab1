import java.io.*;
import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите название файла: ");
        String fileName = scanner.nextLine();

        File file = new File(fileName);
        if (file.exists()) {
            System.out.println("Размер файла \"" + fileName + "\": " + file.length() + " байт");
        } else {
            System.out.println("Файл \"" + fileName + "\" не найден.");
        }
    }
}
