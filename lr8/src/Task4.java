import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import java.io.*;

public class Task4 {

    public static void main(String[] args) throws IOException {
        String filePath = "lr8/example.xlsx";

        // Создание Excel
        createExcel(filePath);

        // Чтение Excel
        readExcel(filePath);
    }

    static void createExcel(String filePath) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Товары");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Название");
        header.createCell(1).setCellValue("Характеристики");
        header.createCell(2).setCellValue("Стоимость");

        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("Книга");
        row1.createCell(1).setCellValue("200 страниц");
        row1.createCell(2).setCellValue(500);

        Row row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("Компьютер");
        row2.createCell(1).setCellValue("16GB RAM, SSD 512GB");
        row2.createCell(2).setCellValue(75000);

        try (FileOutputStream fos = new FileOutputStream(filePath)) {
            workbook.write(fos);
        }
        workbook.close();

        System.out.println("Excel файл создан: " + filePath);
    }

    static void readExcel(String filePath) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet("Товары");

        System.out.println("Содержимое файла:");
        for (Row row : sheet) {
            for (Cell cell : row) {
                System.out.print(cell.toString() + "\t");
            }
            System.out.println();
        }

        workbook.close();
        fis.close();
    }
}
