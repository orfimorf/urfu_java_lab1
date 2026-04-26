package task_1924;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.close();

        if (n % 4 == 0 || n % 4 == 3) {
            System.out.println("black");
        } else {
            System.out.println("grimy");
        }
    }
}
