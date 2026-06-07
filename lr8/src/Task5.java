import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.Scanner;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Task5 {

    static String filePath = "lr8/products.xml";

    public static void main(String[] args) throws Exception {
        File file = new File(filePath);
        if (!file.exists()) {
            createInitialXml();
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== XML Парсер (Покупки) ===");
            System.out.println("1. Показать все товары");
            System.out.println("2. Добавить товар");
            System.out.println("3. Поиск по категории");
            System.out.println("4. Поиск по цене (до)");
            System.out.println("5. Удалить товар по названию");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();
            switch (choice) {
                case "1": showAll(); break;
                case "2": addProduct(scanner); break;
                case "3": searchByCategory(scanner); break;
                case "4": searchByPrice(scanner); break;
                case "5": deleteProduct(scanner); break;
                case "0": System.out.println("Выход."); return;
                default: System.out.println("Неверный выбор.");
            }
        }
    }

    static void createInitialXml() throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("products");
        doc.appendChild(root);

        addProductElement(doc, root, "Молоко", "Молочные", "89.90", "2");
        addProductElement(doc, root, "Хлеб", "Выпечка", "45.00", "1");
        addProductElement(doc, root, "Яблоки", "Фрукты", "120.50", "5");

        saveDocument(doc);
        System.out.println("Начальный XML создан.");
    }

    static void addProductElement(Document doc, Element parent, String name, String category, String price, String quantity) {
        Element product = doc.createElement("product");
        parent.appendChild(product);

        Element nameEl = doc.createElement("name");
        nameEl.setTextContent(name);
        product.appendChild(nameEl);

        Element catEl = doc.createElement("category");
        catEl.setTextContent(category);
        product.appendChild(catEl);

        Element priceEl = doc.createElement("price");
        priceEl.setTextContent(price);
        product.appendChild(priceEl);

        Element qtyEl = doc.createElement("quantity");
        qtyEl.setTextContent(quantity);
        product.appendChild(qtyEl);
    }

    static Document loadDocument() throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(new File(filePath));
        doc.getDocumentElement().normalize();
        return doc;
    }

    static void saveDocument(Document doc) throws Exception {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.transform(new DOMSource(doc), new StreamResult(new File(filePath)));
    }

    static void showAll() throws Exception {
        Document doc = loadDocument();
        NodeList nodeList = doc.getElementsByTagName("product");
        System.out.println("\nВсего товаров: " + nodeList.getLength());
        for (int i = 0; i < nodeList.getLength(); i++) {
            printProduct((Element) nodeList.item(i), i + 1);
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

        Document doc = loadDocument();
        Element root = doc.getDocumentElement();
        addProductElement(doc, root, name, category, price, quantity);
        saveDocument(doc);
        System.out.println("Товар добавлен.");
    }

    static void searchByCategory(Scanner scanner) throws Exception {
        System.out.print("Введите категорию: ");
        String category = scanner.nextLine();

        Document doc = loadDocument();
        NodeList nodeList = doc.getElementsByTagName("product");

        List<Element> found = IntStream.range(0, nodeList.getLength())
                .mapToObj(i -> (Element) nodeList.item(i))
                .filter(el -> el.getElementsByTagName("category").item(0)
                        .getTextContent().equalsIgnoreCase(category))
                .collect(Collectors.toList());

        if (found.isEmpty()) {
            System.out.println("Товары не найдены.");
        } else {
            System.out.println("Найдено: " + found.size());
            for (int i = 0; i < found.size(); i++) {
                printProduct(found.get(i), i + 1);
            }
        }
    }

    static void searchByPrice(Scanner scanner) throws Exception {
        System.out.print("Максимальная цена: ");
        double maxPrice = Double.parseDouble(scanner.nextLine());

        Document doc = loadDocument();
        NodeList nodeList = doc.getElementsByTagName("product");

        List<Element> found = IntStream.range(0, nodeList.getLength())
                .mapToObj(i -> (Element) nodeList.item(i))
                .filter(el -> {
                    double price = Double.parseDouble(el.getElementsByTagName("price").item(0).getTextContent());
                    return price <= maxPrice;
                })
                .collect(Collectors.toList());

        if (found.isEmpty()) {
            System.out.println("Товары не найдены.");
        } else {
            System.out.println("Найдено: " + found.size());
            for (int i = 0; i < found.size(); i++) {
                printProduct(found.get(i), i + 1);
            }
        }
    }

    static void deleteProduct(Scanner scanner) throws Exception {
        System.out.print("Введите название товара для удаления: ");
        String name = scanner.nextLine();

        Document doc = loadDocument();
        NodeList nodeList = doc.getElementsByTagName("product");
        boolean deleted = false;

        for (int i = 0; i < nodeList.getLength(); i++) {
            Element el = (Element) nodeList.item(i);
            String productName = el.getElementsByTagName("name").item(0).getTextContent();
            if (productName.equalsIgnoreCase(name)) {
                el.getParentNode().removeChild(el);
                deleted = true;
                break;
            }
        }

        if (deleted) {
            saveDocument(doc);
            System.out.println("Товар \"" + name + "\" удален.");
        } else {
            System.out.println("Товар не найден.");
        }
    }

    static void printProduct(Element el, int num) {
        System.out.println("\nТовар " + num + ":");
        System.out.println("  Название: " + el.getElementsByTagName("name").item(0).getTextContent());
        System.out.println("  Категория: " + el.getElementsByTagName("category").item(0).getTextContent());
        System.out.println("  Цена: " + el.getElementsByTagName("price").item(0).getTextContent());
        System.out.println("  Количество: " + el.getElementsByTagName("quantity").item(0).getTextContent());
    }
}
