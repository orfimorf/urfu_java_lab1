public class Task4 {

    static class Node {
        int value;
        Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    public static void main(String[] args) {
        Node n1 = new Node(1, null);
        Node n2 = new Node(2, null);
        Node n3 = new Node(3, null);
        Node n4 = new Node(4, null);
        Node n5 = new Node(5, null);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n5;

        Node head = n1;

        System.out.print("Список: ");
        Node ref = head;
        while (ref != null) {
            System.out.print(ref.value);
            if (ref.next != null) System.out.print(" -> ");
            ref = ref.next;
        }
        System.out.println();
    }
}
