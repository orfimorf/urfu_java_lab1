import java.util.Scanner;

public class Task8 {

    static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    static Node createHead(int n, Scanner scanner) {
        Node head = null;
        for (int i = 0; i < n; i++) {
            System.out.print("Введите элемент " + (i + 1) + ": ");
            int value = scanner.nextInt();
            head = new Node(value, head);
        }
        return head;
    }

    static Node createTail(int n, Scanner scanner) {
        if (n == 0) return null;
        System.out.print("Введите элемент 1: ");
        Node head = new Node(scanner.nextInt(), null);
        Node tail = head;
        for (int i = 1; i < n; i++) {
            System.out.print("Введите элемент " + (i + 1) + ": ");
            tail.next = new Node(scanner.nextInt(), null);
            tail = tail.next;
        }
        return head;
    }

    static String toString(Node head) {
        if (head == null) return "[]";
        StringBuilder sb = new StringBuilder("[");
        Node ref = head;
        while (ref != null) {
            sb.append(ref.value);
            if (ref.next != null) sb.append(" -> ");
            ref = ref.next;
        }
        sb.append("]");
        return sb.toString();
    }

    static Node addFirst(Node head, int value) {
        return new Node(value, head);
    }

    static Node addLast(Node head, int value) {
        Node newNode = new Node(value, null);
        if (head == null) return newNode;
        Node ref = head;
        while (ref.next != null) {
            ref = ref.next;
        }
        ref.next = newNode;
        return head;
    }

    static Node insert(Node head, int value, int pos) {
        Node newNode = new Node(value, null);
        if (pos == 1) {
            newNode.next = head;
            return newNode;
        }
        Node ref = head;
        int k = 1;
        while (ref.next != null && k < pos - 1) {
            ref = ref.next;
            k++;
        }
        newNode.next = ref.next;
        ref.next = newNode;
        return head;
    }

    static Node removeFirst(Node head) {
        if (head == null) return null;
        return head.next;
    }

    static Node removeLast(Node head) {
        if (head == null || head.next == null) return null;
        Node ref = head;
        while (ref.next.next != null) {
            ref = ref.next;
        }
        ref.next = null;
        return head;
    }

    static Node remove(Node head, int pos) {
        if (head == null) return null;
        if (pos == 1) return head.next;
        Node ref = head;
        int k = 1;
        while (ref.next != null && k < pos - 1) {
            ref = ref.next;
            k++;
        }
        if (ref.next != null) {
            ref.next = ref.next.next;
        }
        return head;
    }

    static Node createHeadRec(int n, Scanner scanner, Node current) {
        if (n == 0) return current;
        System.out.print("Введите элемент: ");
        int value = scanner.nextInt();
        Node newHead = new Node(value, current);
        return createHeadRec(n - 1, scanner, newHead);
    }

    static Node createTailRec(int n, Scanner scanner) {
        if (n == 0) return null;
        System.out.print("Введите элемент: ");
        int value = scanner.nextInt();
        Node rest = createTailRec(n - 1, scanner);
        return new Node(value, rest);
    }

    static String toStringRec(Node node) {
        if (node == null) return "]";
        if (node.next == null) return node.value + "]";
        return node.value + " -> " + toStringRec(node.next);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Итеративный ввод с хвоста (3 элемента) ===");
        Node list = createTail(3, scanner);
        System.out.println("Список: " + toString(list));

        System.out.println("\n=== Операции со списком ===");

        list = addFirst(list, 0);
        System.out.println("addFirst(0):       " + toString(list));

        list = addLast(list, 99);
        System.out.println("addLast(99):       " + toString(list));

        list = insert(list, 55, 3);
        System.out.println("insert(55, pos=3): " + toString(list));

        list = removeFirst(list);
        System.out.println("removeFirst():     " + toString(list));

        list = removeLast(list);
        System.out.println("removeLast():      " + toString(list));

        list = remove(list, 2);
        System.out.println("remove(pos=2):     " + toString(list));

        System.out.println("\n=== Рекурсивный ввод с хвоста (3 элемента) ===");
        Node recList = createTailRec(3, scanner);
        System.out.println("Список: [" + toStringRec(recList));

        System.out.println("\n=== Рекурсивный ввод с головы (3 элемента) ===");
        Node recListHead = createHeadRec(3, scanner, null);
        System.out.println("Список: [" + toStringRec(recListHead));
    }
}
