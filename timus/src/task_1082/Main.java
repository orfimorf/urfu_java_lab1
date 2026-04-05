package task_1082;

import java.util.Scanner;

// Задача 1082: Superprimes
// Суперпростое число - это простое число, чей порядковый номер в ряду простых чисел тоже является простым.
// Вывести все суперпростые числа, не превышающие N.
// Пример: простые: p1=2, p2=3, p3=5, p4=7, p5=11, p6=13, p7=17...
// Суперпростые (позиции 2,3,5,7,11,... тоже простые): 3, 5, 11, 17, 31, ...
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // Решето Эратосфена до N
        boolean[] isComposite = new boolean[n + 1];
        for (int i = 2; i * i <= n; i++) {
            if (!isComposite[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isComposite[j] = true;
                }
            }
        }

        // Собираем простые числа до N с их порядковыми номерами
        // Одновременно проверяем, является ли позиция тоже простой
        int position = 0;
        StringBuilder result = new StringBuilder();
        for (int i = 2; i <= n; i++) {
            if (!isComposite[i]) {
                position++;
                // Проверяем: является ли position простым числом
                if (position >= 2 && !isComposite[position]) {
                    if (result.length() > 0) result.append("\n");
                    result.append(i);
                }
            }
        }

        System.out.println(result);
    }
}
