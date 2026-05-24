import java.io.*;

public class Task3 {

    public static void main(String[] args) throws IOException {
        String fileName = "lr7/test.txt";
        File file = new File(fileName);
        if (!file.exists()) {
            System.out.println("Файл \"" + fileName + "\" не найден.");
            return;
        }

        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            while (br.readLine() != null) {
                count++;
            }
        }

        System.out.println("Файл: " + file.getName());
        System.out.println("Количество строк: " + count);
    }
}