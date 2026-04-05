import java.util.Scanner;

public class Task2 {

    static String toBinary(int n) {
        if (n == 0) return "0";
        if (n == 1) return "1";
        return toBinary(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите целое число: ");
        int n = scanner.nextInt();

        String sign = n < 0 ? "-" : "";
        String binary = (n == 0) ? "0" : toBinary(Math.abs(n));

        System.out.println(n + " в двоичной системе счисления: " + sign + binary);
    }
}
