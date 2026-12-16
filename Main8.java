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

public class Main8 {

    static boolean isPalindrome(Node head) {

        if (head == null) {
            return true;
        }

        Node left = head;
        Node right = head;

        // Move right pointer to the last node
        while (right.next != null) {
            right = right.next;
        }

        // Compare from both ends
        while (left != right && left.prev != right) {

            if (left.val != right.val) {
                return false;
            }

            left = left.next;
            right = right.prev;
        }

        return true;
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        head.next = new Node(20);
        head.next.prev = head;

        head.next.next = new Node(30);
        head.next.next.prev = head.next;

        head.next.next.next = new Node(20);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new Node(10);
        head.next.next.next.next.prev = head.next.next.next;

        if (isPalindrome(head)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }
    }
}
