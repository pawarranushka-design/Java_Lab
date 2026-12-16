class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

public class Main4 {

    static Node deleteNode(Node head, int K) {

        Node temp = head;

        if (K == 1) {
            head = head.next;

            if (head != null) {
                head.prev = null;
            }

            return head;
        }

        int count = 1;

        while (count < K && temp != null) {
            temp = temp.next;
            count++;
        }

        if (temp != null) {
            temp.prev.next = temp.next;

            if (temp.next != null) {
                temp.next.prev = temp.prev;
            }
        }

        return head;
    }

    static void printList(Node head) {

        if (head == null) {
            System.out.println("Empty");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val);

            if (temp.next != null) {
                System.out.print("<->");
            }

            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.prev = head;
        head.next.next = new Node(30);
        head.next.next.prev = head.next;
        head.next.next.next = new Node(40);
        head.next.next.next.prev = head.next.next;

        int K = 2;

        head = deleteNode(head, K);

        printList(head);
    }
}