
class DNode {
    int data;
    DNode prev, next;

    DNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

class DoublyLinkedList {
    DNode head, tail;

    void insert(int data) {
        DNode newNode = new DNode(data);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    void findPairs(int T) {
        DNode left = head;
        DNode right = tail;

        boolean found = false;

        while (left != null && right != null
                && left != right && left.prev != right) {

            int sum = left.data + right.data;

            if (sum == T) {
                System.out.println(left.data + " + "
                        + right.data + " = " + T);

                found = true;

                left = left.next;
                right = right.prev;
            }
            else if (sum < T) {
                left = left.next;
            }
            else {
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("No pairs found");
        }
    }
}

public class Main9 {
    public static void main(String[] args) {

        DoublyLinkedList list = new DoublyLinkedList();

        list.insert(1);
        list.insert(2);
        list.insert(3);
        list.insert(4);
        list.insert(5);
        list.insert(6);
        list.insert(7);

        int T = 8;

        list.findPairs(T);
    }
}
