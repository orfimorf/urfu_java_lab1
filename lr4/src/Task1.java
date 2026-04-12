import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size = 0;
        int[] array = null;

        try {
            System.out.print("Введите размер массива: ");
            size = scanner.nextInt();

            if (size <= 0) {
                throw new IllegalArgumentException("Размер массива должен быть положительным числом");
            }

            array = new int[size];
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ошибка: введена строка вместо числа (InputMismatchException)");
            return;
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
            return;
        } finally {
            System.out.println("Блок finally: ввод размера массива завершён");
        }

        try {
            System.out.println("Введите " + size + " элементов массива:");
            for (int i = 0; i < size; i++) {
                System.out.print("Элемент [" + i + "]: ");
                array[i] = scanner.nextInt();
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ошибка: введена строка вместо целого числа (InputMismatchException)");
            System.out.println("Несоответствие числового типа данных");
            return;
        } finally {
            System.out.println("Блок finally: ввод элементов массива завершён");
        }

        try {
            int sum = 0;
            int count = 0;

            for (int i = 0; i < array.length; i++) {
                if (array[i] > 0) {
                    sum += array[i];
                    count++;
                }
            }

            if (count == 0) {
                throw new ArithmeticException("Положительные элементы в массиве отсутствуют");
            }

            double average = (double) sum / count;
            System.out.println("Среднее значение положительных элементов: " + average);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage() + " (ArithmeticException)");
        } finally {
            System.out.println("Блок finally: вычисление завершено");
        }
    }
}
