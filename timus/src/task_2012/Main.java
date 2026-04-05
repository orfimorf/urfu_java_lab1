package task_2012;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int f = scanner.nextInt();
        System.out.println((12 - f) * 45 <= 240 ? "YES" : "NO");
    }
}
