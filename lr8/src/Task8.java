import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import java.io.*;
import java.util.Scanner;

public class Task8 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String filePath = "lr8/example.xlsx";

        // Создание файла
        try {
            createExcel(filePath);
        } catch (IOException e) {
            System.out.println("Ошибка создания файла: " + e.getMessage());
            return;
        }

        // Чтение с обработкой ошибок
        System.out.print("Введите имя листа для чтения: ");
        String sheetName = scanner.nextLine();
        readExcel(filePath, sheetName);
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

    static void readExcel(String filePath, String sheetName) {
        File file = new File(filePath);

        if (!file.exists()) {
            System.out.println("Ошибка: файл \"" + filePath + "\" не найден.");
            System.out.println("Рекомендация: проверьте путь к файлу.");
            return;
        }

        if (!filePath.endsWith(".xlsx")) {
            System.out.println("Ошибка: неподдерживаемый формат файла.");
            System.out.println("Рекомендация: используйте файл в формате .xlsx");
            return;
        }

        try (FileInputStream fis = new FileInputStream(file);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("Ошибка: лист \"" + sheetName + "\" не найден.");
                System.out.println("Доступные листы:");
                for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                    System.out.println("  - " + workbook.getSheetName(i));
                }
                System.out.println("Рекомендация: введите имя листа из списка выше.");
                return;
            }

            System.out.println("\nСодержимое листа \"" + sheetName + "\":");
            for (Row row : sheet) {
                for (Cell cell : row) {
                    switch (cell.getCellType()) {
                        case STRING:
                            System.out.print(cell.getStringCellValue() + "\t");
                            break;
                        case NUMERIC:
                            System.out.print(cell.getNumericCellValue() + "\t");
                            break;
                        case BOOLEAN:
                            System.out.print(cell.getBooleanCellValue() + "\t");
                            break;
                        default:
                            System.out.print(cell.toString() + "\t");
                    }
                }
                System.out.println();
            }

        } catch (Exception e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
            System.out.println("Рекомендация: убедитесь, что файл не поврежден и имеет формат XLSX.");
        }
    }
}
