import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rows = 3;
        int cols = 4;
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        System.out.println("Матрица:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        try {
            System.out.print("Введите номер столбца (0 - " + (cols - 1) + "): ");
            int colNumber = scanner.nextInt();

            System.out.println("Столбец " + colNumber + ":");
            for (int i = 0; i < rows; i++) {
                System.out.println(matrix[i][colNumber]);
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ошибка: введена строка вместо числа (InputMismatchException)");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Ошибка: нет столбца с таким номером (ArrayIndexOutOfBoundsException)");
        } finally {
            System.out.println("Блок finally: работа программы завершена");
        }
    }
}
