import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int size = 0;
        byte[] array = null;

        try {
            System.out.print("Введите размер массива: ");
            size = scanner.nextInt();

            if (size <= 0) {
                throw new IllegalArgumentException("Размер массива должен быть положительным");
            }

            array = new byte[size];
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ошибка: введена строка вместо числа (InputMismatchException)");
            return;
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
            return;
        } finally {
            System.out.println("Блок finally: ввод размера завершён");
        }

        try {
            System.out.println("Введите " + size + " элементов (диапазон byte: -128..127):");
            for (int i = 0; i < size; i++) {
                System.out.print("Элемент [" + i + "]: ");
                int value = scanner.nextInt();

                if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
                    throw new IllegalArgumentException(
                        "Значение " + value + " выходит за границы диапазона типа byte (-128..127)"
                    );
                }

                array[i] = (byte) value;
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Ошибка: введена строка вместо числа (InputMismatchException)");
            return;
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage() + " (IllegalArgumentException)");
            return;
        } finally {
            System.out.println("Блок finally: ввод элементов завершён");
        }

        try {
            int sum = 0;
            for (int i = 0; i < array.length; i++) {
                sum += array[i];
            }

            if (sum < Byte.MIN_VALUE || sum > Byte.MAX_VALUE) {
                throw new ArithmeticException(
                    "Сумма " + sum + " выходит за границы диапазона типа byte (-128..127)"
                );
            }

            byte result = (byte) sum;
            System.out.println("Сумма элементов массива (byte): " + result);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage() + " (ArithmeticException)");
        } finally {
            System.out.println("Блок finally: вычисление завершено");
        }
    }
}
