public class Task7 {

    static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    static void printList(Node head) {
        Node ref = head;
        while (ref != null) {
            System.out.print(ref.value);
            if (ref.next != null) System.out.print(" -> ");
            ref = ref.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Способ 1: построение с головы ===");
        Node head1 = null;
        for (int i = 5; i >= 1; i--) {
            head1 = new Node(i, head1);
        }
        System.out.print("Список: ");
        printList(head1);

        System.out.println("\n=== Способ 2: построение с хвоста ===");
        Node head2 = new Node(1, null);
        Node tail = head2;
        for (int i = 2; i <= 5; i++) {
            tail.next = new Node(i, null);
            tail = tail.next;
        }
        System.out.print("Список: ");
        printList(head2);
    }
}
