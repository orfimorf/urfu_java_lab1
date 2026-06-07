import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Task3 {

    public static void main(String[] args) {
        try {
            Document doc = Jsoup.connect("https://itlearn.ru/first-steps").get();
            System.out.println("Заголовок страницы: " + doc.title());
            System.out.println("\nСсылки на странице:");

            Elements links = doc.select("a[href]");
            for (Element link : links) {
                System.out.println(link.attr("abs:href"));
            }
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
