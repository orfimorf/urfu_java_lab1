package task_1003;

import java.util.ArrayList;
import java.util.Scanner;

// Задача 1003: Parity
// Среди N чисел ровно одно число имеет чётность, отличную от остальных. Найти это число.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        ArrayList<Integer> odds = new ArrayList<>();
        ArrayList<Integer> evens = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = scanner.nextInt();
            if (x % 2 == 0) {
                evens.add(x);
            } else {
                odds.add(x);
            }
        }

        // Группа с одним элементом содержит "чужака"
        if (odds.size() == 1) {
            System.out.println(odds.get(0));
        } else {
            System.out.println(evens.get(0));
        }
    }
}
