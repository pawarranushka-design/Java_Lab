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

public class Main3 {

    static Node insertAfter(Node head, int X, int P) {
        Node temp = head;
        int count = 0;

        while (count < P && temp != null) {
            temp = temp.next;
            count++;
        }

        if (temp != null) {
            Node curr = new Node(X);

            curr.next = temp.next;
            curr.prev = temp;

            if (temp.next != null) {
                temp.next.prev = curr;
            }

            temp.next = curr;
        }

        return head;
    }

    static void printList(Node head) {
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

        head = insertAfter(head, 50, 1);

        printList(head);
    }
}
