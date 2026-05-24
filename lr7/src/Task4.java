import java.io.*;

public class Task4 {

    public static void main(String[] args) throws IOException {
        File source = new File("lr7/test.txt");
        File destination = new File("lr7/copy.txt");

        if (!source.exists()) {
            System.out.println("Файл \"" + source.getPath() + "\" не найден.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(source));
             BufferedWriter bw = new BufferedWriter(new FileWriter(destination))) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line);
                bw.newLine();
            }
        }

        System.out.println("Файл скопирован: " + source.getPath() + " -> " + destination.getPath());

        // Проверяем содержимое копии
        try (BufferedReader br = new BufferedReader(new FileReader(destination))) {
            String line;
            System.out.println("Содержимое копии:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}