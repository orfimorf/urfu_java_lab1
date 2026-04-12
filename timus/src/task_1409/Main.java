package task_1409;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Количество банок, простреленных Гарри: ");
        int HarryCans = in.nextInt();
        int missedHarryCans = 10 - HarryCans;


        System.out.println("Количество банок, простреленных Ларри: ");
        int LarryCans = in.nextInt();
        int missedLarryCans = 10 - LarryCans;

        System.out.println("Гарри не прострелил банок: " + missedHarryCans);
        System.out.println("Ларри не прострелил банок: " + missedLarryCans);

        in.close();
    }
}
