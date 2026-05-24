import java.io.*;
import java.nio.charset.StandardCharsets;

public class Task1 {

    public static void main(String[] args) throws Exception {
        example1_File();
        example2_ByteStream();
        example3_ReaderWriter();
        example4_Buffered();
        example5_StreamConvert();
        example6_PrintWriter();
        example7_Serialization();
    }

    // 1.1 Работа с классом File
    static void example1_File() throws IOException {
        System.out.println("=== Пример 1.1: Класс File ===");
        File folder = new File("example_folder");
        if (!folder.exists()) {
            folder.mkdir();
            System.out.println("Папка создана: " + folder.getAbsolutePath());
        }

        File file = new File(folder, "example_file.txt");
        if (!file.exists()) {
            file.createNewFile();
            System.out.println("Файл создан: " + file.getAbsolutePath());
        }

        file.delete();
        System.out.println("Файл удален.");
        folder.delete();
        System.out.println("Папка удалена.");
        System.out.println();
    }

    // 1.2 Байтовый ввод/вывод (FileInputStream / FileOutputStream)
    static void example2_ByteStream() throws IOException {
        System.out.println("=== Пример 1.2: Байтовые потоки ===");
        String data = "Hello, байтовые потоки!";
        File file = new File("example_file.txt");

        try (FileOutputStream fos = new FileOutputStream(file)) {
            fos.write(data.getBytes(StandardCharsets.UTF_8));
            System.out.println("Данные записаны в файл.");
        }

        try (FileInputStream fis = new FileInputStream(file)) {
            byte[] bytes = fis.readAllBytes();
            System.out.println("Прочитано из файла: " + new String(bytes, StandardCharsets.UTF_8));
        }

        file.delete();
        System.out.println("Файл удален.");
        System.out.println();
    }

    // 1.3 FileReader / FileWriter
    static void example3_ReaderWriter() throws IOException {
        System.out.println("=== Пример 1.3: FileReader / FileWriter ===");
        String data = "Hello, символьные потоки!";
        File file = new File("example_file.txt");

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(data);
            System.out.println("Данные записаны в файл.");
        }

        try (FileReader reader = new FileReader(file)) {
            int ch;
            StringBuilder sb = new StringBuilder();
            while ((ch = reader.read()) != -1) {
                sb.append((char) ch);
            }
            System.out.println("Прочитано из файла: " + sb);
        }

        file.delete();
        System.out.println("Файл удален.");
        System.out.println();
    }

    // 1.4 Буферизация (BufferedReader / BufferedWriter)
    static void example4_Buffered() throws IOException {
        System.out.println("=== Пример 1.4: Буферизация ===");
        String data = "Hello, буферизованные потоки!";
        File file = new File("example_file.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(data);
            System.out.println("Данные записаны в файл.");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Прочитано из файла: " + line);
            }
        }

        file.delete();
        System.out.println("Файл удален.");
        System.out.println();
    }

    // 1.5 Преобразование байтовых потоков в символьные
    static void example5_StreamConvert() throws IOException {
        System.out.println("=== Пример 1.5: Преобразование потоков ===");
        File inputFile = new File("input.txt");
        File outputFile = new File("output.txt");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(inputFile))) {
            bw.write("hello world");
            bw.newLine();
            bw.write("java streams");
        }
        System.out.println("Создан input.txt");

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(inputFile), StandardCharsets.UTF_8));
             BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(outputFile), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                bw.write(line.toUpperCase());
                bw.newLine();
            }
        }
        System.out.println("Данные преобразованы в верхний регистр и записаны в output.txt");

        try (BufferedReader br = new BufferedReader(new FileReader(outputFile))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("output.txt: " + line);
            }
        }

        inputFile.delete();
        outputFile.delete();
        System.out.println("Файлы удалены.");
        System.out.println();
    }

    // 1.6 PrintWriter
    static void example6_PrintWriter() throws IOException {
        System.out.println("=== Пример 1.6: PrintWriter ===");
        File file = new File("example_file.txt");

        try (PrintWriter pw = new PrintWriter(file, "UTF-8")) {
            pw.println("Строка 1");
            pw.println("Строка 2");
            pw.print("Строка 3 без перехода");
            System.out.println("Данные записаны через PrintWriter.");
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println("Прочитано: " + line);
            }
        }

        // Вывод на консоль через PrintWriter
        PrintWriter console = new PrintWriter(System.out, true);
        console.println("Вывод на консоль через PrintWriter");

        file.delete();
        System.out.println("Файл удален.");
        System.out.println();
    }

    // 1.7 Сериализация
    static void example7_Serialization() throws Exception {
        System.out.println("=== Пример 1.7: Сериализация ===");
        Person person = new Person("Иван", 25);
        File file = new File("person.ser");

        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(person);
            System.out.println("Объект сериализован: " + person);
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            Person restored = (Person) ois.readObject();
            System.out.println("Объект десериализован: " + restored);
        }

        file.delete();
        System.out.println("Файл удален.");
        System.out.println();
    }
}

class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}
