public class Task1 {

    static void example1(int x) {
        if (x >= 0 && x < 20) {
            System.out.println(x);
            example1(2 * x + 1);
        }
    }

    static void example2(int x) {
        if (x >= 0 && x < 20) {
            example2(2 * x + 1);
            System.out.println(x);
        }
    }

    static void example3(int x) {
        if (x >= 0 && x < 20) {
            System.out.println("До вызова: " + x);
            example3(2 * x + 1);
            System.out.println("После вызова: " + x);
        }
    }

    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    static int fibonacci(int n, int depth) {
        String indent = "  ".repeat(depth);
        System.out.println(indent + "fib(" + n + ")");
        if (n <= 1) {
            System.out.println(indent + "=> " + n);
            return n;
        }
        int left = fibonacci(n - 1, depth + 1);
        int right = fibonacci(n - 2, depth + 1);
        int result = left + right;
        System.out.println(indent + "fib(" + n + ") = " + left + " + " + right + " = " + result);
        return result;
    }

    public static void main(String[] args) {
        System.out.println("=== Пример 1: последовательность x = 2*x+1 (прямой порядок) ===");
        example1(1);

        System.out.println("\n=== Пример 2: последовательность x = 2*x+1 (обратный порядок) ===");
        example2(1);

        System.out.println("\n=== Пример 3: вывод до и после рекурсивного вызова ===");
        example3(1);

        System.out.println("\n=== Пример 4: факториал ===");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + "! = " + factorial(i));
        }

        System.out.println("\n=== Пример 5: числа Фибоначчи с деревом рекурсивных вызовов ===");
        System.out.println("Дерево рекурсивных вызовов для fib(5):");
        int result = fibonacci(5, 0);
        System.out.println("Результат: fib(5) = " + result);

        System.out.println("\nПоследовательность чисел Фибоначчи (0..10):");
        for (int i = 0; i <= 10; i++) {
            System.out.print(fibonacci(i, 0) + " ");
        }
        System.out.println();
    }
}
