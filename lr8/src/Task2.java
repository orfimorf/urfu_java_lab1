import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.FileReader;
import java.io.FileWriter;

public class Task2 {

    public static void main(String[] args) throws Exception {
        String filePath = "lr8/products.json";
        createJson(filePath);
        readJson(filePath);
    }

    static void createJson(String filePath) throws Exception {
        JSONObject root = new JSONObject();
        JSONArray products = new JSONArray();

        JSONObject p1 = new JSONObject();
        p1.put("name", "Молоко");
        p1.put("category", "Молочные");
        p1.put("price", "89.90");
        p1.put("quantity", "2");
        products.add(p1);

        JSONObject p2 = new JSONObject();
        p2.put("name", "Хлеб");
        p2.put("category", "Выпечка");
        p2.put("price", "45.00");
        p2.put("quantity", "1");
        products.add(p2);

        JSONObject p3 = new JSONObject();
        p3.put("name", "Яблоки");
        p3.put("category", "Фрукты");
        p3.put("price", "120.50");
        p3.put("quantity", "5");
        products.add(p3);

        root.put("products", products);

        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(root.toJSONString());
            System.out.println("JSON файл создан: " + filePath);
        }
    }

    static void readJson(String filePath) throws Exception {
        JSONParser parser = new JSONParser();
        Object obj = parser.parse(new FileReader(filePath));
        JSONObject jsonObject = (JSONObject) obj;

        JSONArray products = (JSONArray) jsonObject.get("products");
        System.out.println("Количество товаров: " + products.size());

        for (Object item : products) {
            JSONObject product = (JSONObject) item;
            System.out.println("\nТовар:");
            System.out.println("  Название: " + product.get("name"));
            System.out.println("  Категория: " + product.get("category"));
            System.out.println("  Цена: " + product.get("price"));
            System.out.println("  Количество: " + product.get("quantity"));
        }
    }
}
