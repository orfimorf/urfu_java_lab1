package task_2100;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int count = 2;

        for (int i = 0; i < n; i++) {
            String response = in.next();
            count++;

            if (response.contains("+one")) {
                count++;
            }
        }

        if (count == 13) {
            count++;
        }

        System.out.println(count * 100);

        in.close();
    }
}
