import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class Task1 {

    public static void main(String[] args) throws Exception {
        String filePath = "lr8/products.xml";
        createXml(filePath);
        readXml(filePath);
    }

    static void createXml(String filePath) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.newDocument();

        Element root = doc.createElement("products");
        doc.appendChild(root);

        addProductElement(doc, root, "Молоко", "Молочные", "89.90", "2");
        addProductElement(doc, root, "Хлеб", "Выпечка", "45.00", "1");
        addProductElement(doc, root, "Яблоки", "Фрукты", "120.50", "5");

        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.transform(new DOMSource(doc), new StreamResult(new File(filePath)));

        System.out.println("XML файл создан: " + filePath);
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

    static void readXml(String filePath) throws Exception {
        File file = new File(filePath);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document doc = builder.parse(file);
        doc.getDocumentElement().normalize();

        System.out.println("Корневой элемент: " + doc.getDocumentElement().getNodeName());

        NodeList nodeList = doc.getElementsByTagName("product");
        for (int i = 0; i < nodeList.getLength(); i++) {
            Element el = (Element) nodeList.item(i);
            System.out.println("\nТовар " + (i + 1) + ":");
            System.out.println("  Название: " + el.getElementsByTagName("name").item(0).getTextContent());
            System.out.println("  Категория: " + el.getElementsByTagName("category").item(0).getTextContent());
            System.out.println("  Цена: " + el.getElementsByTagName("price").item(0).getTextContent());
            System.out.println("  Количество: " + el.getElementsByTagName("quantity").item(0).getTextContent());
        }
    }
}
