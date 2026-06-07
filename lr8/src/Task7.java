import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import java.io.*;

public class Task7 {

    public static void main(String[] args) {
        String url = "https://itlearn.ru/first-steps";
        String outputFile = "lr8/parsed_links.txt";
        int maxRetries = 3;

        Document doc = null;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                System.out.println("Попытка подключения #" + attempt + " к " + url);
                doc = Jsoup.connect(url)
                        .timeout(10000)
                        .userAgent("Mozilla/5.0")
                        .get();
                System.out.println("Подключение успешно.");
                break;
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
                if (attempt < maxRetries) {
                    System.out.println("Повторная попытка через 2 секунды...");
                    try { Thread.sleep(2000); } catch (InterruptedException ie) { break; }
                } else {
                    System.out.println("Не удалось подключиться после " + maxRetries + " попыток.");
                    return;
                }
            }
        }

        System.out.println("Заголовок: " + doc.title());

        Elements links = doc.select("a[href]");
        System.out.println("Найдено ссылок: " + links.size());

        // Запись в файл
        try (PrintWriter pw = new PrintWriter(new FileWriter(outputFile))) {
            pw.println("Страница: " + url);
            pw.println("Заголовок: " + doc.title());
            pw.println("Количество ссылок: " + links.size());
            pw.println();

            for (Element link : links) {
                String href = link.attr("abs:href");
                String text = link.text();
                pw.println(text + " -> " + href);
                System.out.println(text + " -> " + href);
            }

            System.out.println("\nДанные сохранены в файл: " + outputFile);
        } catch (IOException e) {
            System.out.println("Ошибка записи в файл: " + e.getMessage());
        }
    }
}
