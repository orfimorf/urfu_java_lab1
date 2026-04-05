import java.util.ArrayList;
import java.util.LinkedList;

public class Task6 {

    static int josephusArrayList(int n) {
        ArrayList<Integer> people = new ArrayList<>();
        for (int i = 1; i <= n; i++) people.add(i);

        int index = 0;
        while (people.size() > 1) {
            index = (index + 1) % people.size();
            people.remove(index);
            if (index >= people.size()) index = 0;
        }
        return people.get(0);
    }

    static int josephusLinkedList(int n) {
        LinkedList<Integer> people = new LinkedList<>();
        for (int i = 1; i <= n; i++) people.add(i);

        int index = 0;
        while (people.size() > 1) {
            index = (index + 1) % people.size();
            people.remove(index);
            if (index >= people.size()) index = 0;
        }
        return people.get(0);
    }

    static long measureArrayList(int n) {
        long start = System.nanoTime();
        josephusArrayList(n);
        return System.nanoTime() - start;
    }

    static long measureLinkedList(int n) {
        long start = System.nanoTime();
        josephusLinkedList(n);
        return System.nanoTime() - start;
    }

    public static void main(String[] args) {
        int n = 100;

        System.out.println("Задача Иосифа: N = " + n + ", вычеркивается каждый второй");
        System.out.println("Выживший (ArrayList):    " + josephusArrayList(n));
        System.out.println("Выживший (LinkedList):   " + josephusLinkedList(n));

        int[] sizes = {1000, 10000, 100000};
        System.out.println("\nСравнение времени выполнения (наносекунды):");
        System.out.printf("%-12s %-20s %-20s%n", "N", "ArrayList", "LinkedList");
        for (int size : sizes) {
            long timeAL = measureArrayList(size);
            long timeLL = measureLinkedList(size);
            System.out.printf("%-12d %-20d %-20d%n", size, timeAL, timeLL);
        }

        System.out.println("\nВывод: ArrayList работает быстрее при операциях удаления по индексу,");
        System.out.println("так как LinkedList требует обхода списка для получения элемента по индексу (O(n)),");
        System.out.println("тогда как ArrayList обращается к элементу за O(1), но сдвигает элементы за O(n).");
        System.out.println("При больших N LinkedList значительно медленнее из-за затрат на обход.");
    }
}
