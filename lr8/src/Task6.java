import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import java.io.*;
import java.util.Iterator;
import java.util.Scanner;

public class Task6 {

    static String filePath = "lr8/products.json";

    public static void main(String[] args) throws Exception {
        File file = new File(filePath);
        if (!file.exists()) {
            createInitialJson();
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== JSON Парсер (Покупки) ===");
            System.out.println("1. Показать все товары");
            System.out.println("2. Добавить товар");
            System.out.println("3. Поиск по категории");
            System.out.println("4. Удалить товар по названию");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": showAll(); break;
                case "2": addProduct(scanner); break;
                case "3": searchByCategory(scanner); break;
                case "4": deleteProduct(scanner); break;
                case "0": System.out.println("Выход."); return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    static void createInitialJson() throws Exception {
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
        }
        System.out.println("Начальный JSON создан.");
    }

    static JSONObject loadJson() throws Exception {
        JSONParser parser = new JSONParser();
        return (JSONObject) parser.parse(new FileReader(filePath));
    }

    static void saveJson(JSONObject jsonObject) throws Exception {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write(jsonObject.toJSONString());
        }
    }

    static void showAll() throws Exception {
        JSONObject jsonObject = loadJson();
        JSONArray products = (JSONArray) jsonObject.get("products");
        System.out.println("Количество товаров: " + products.size());

        for (Object item : products) {
            JSONObject product = (JSONObject) item;
            System.out.println("\n  Название: " + product.get("name"));
            System.out.println("  Категория: " + product.get("category"));
            System.out.println("  Цена: " + product.get("price"));
            System.out.println("  Количество: " + product.get("quantity"));
        }
    }

    static void addProduct(Scanner scanner) throws Exception {
        System.out.print("Название: ");
        String name = scanner.nextLine();
        System.out.print("Категория: ");
        String category = scanner.nextLine();
        System.out.print("Цена: ");
        String price = scanner.nextLine();
        System.out.print("Количество: ");
        String quantity = scanner.nextLine();

        JSONObject jsonObject = loadJson();
        JSONArray products = (JSONArray) jsonObject.get("products");

        JSONObject newProduct = new JSONObject();
        newProduct.put("name", name);
        newProduct.put("category", category);
        newProduct.put("price", price);
        newProduct.put("quantity", quantity);
        products.add(newProduct);

        saveJson(jsonObject);
        System.out.println("Товар добавлен.");
    }

    static void searchByCategory(Scanner scanner) throws Exception {
        System.out.print("Введите категорию: ");
        String category = scanner.nextLine();

        JSONObject jsonObject = loadJson();
        JSONArray products = (JSONArray) jsonObject.get("products");

        System.out.println("Результаты поиска:");
        ((java.util.List<?>) products).stream()
                .filter(item -> item instanceof JSONObject)
                .map(item -> (JSONObject) item)
                .filter(p -> category.equalsIgnoreCase((String) p.get("category")))
                .forEach(p -> {
                    System.out.println("\n  Название: " + p.get("name"));
                    System.out.println("  Категория: " + p.get("category"));
                    System.out.println("  Цена: " + p.get("price"));
                    System.out.println("  Количество: " + p.get("quantity"));
                });
    }

    static void deleteProduct(Scanner scanner) throws Exception {
        System.out.print("Введите название товара для удаления: ");
        String name = scanner.nextLine();

        JSONObject jsonObject = loadJson();
        JSONArray products = (JSONArray) jsonObject.get("products");

        Iterator iterator = products.iterator();
        boolean deleted = false;
        while (iterator.hasNext()) {
            JSONObject product = (JSONObject) iterator.next();
            if (name.equalsIgnoreCase((String) product.get("name"))) {
                iterator.remove();
                deleted = true;
            }
        }

        if (deleted) {
            saveJson(jsonObject);
            System.out.println("Товар \"" + name + "\" удален.");
        } else {
            System.out.println("Товар не найден.");
        }
    }
}
