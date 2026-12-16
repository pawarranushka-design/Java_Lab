import java.util.*;

class Node{
  int val;
  Node next;
  Node prev;
  Node(int val){
    this.val=val;
    this.next=null;
    this.prev=null;
  }
}

public class Main2 {
  
  static void printForward(Node head){
    Node ptr=head;
    while(ptr!=null){
      System.out.print(ptr.val+"<->");
      ptr=ptr.next;
    }
    System.out.println();
  }

  static void printBackward(Node head){
    Node ptr=head;
    while(ptr.next!=null){
      ptr=ptr.next;
    }
    while(ptr!=null){
      System.out.print(ptr.val+"<->");
      ptr=ptr.prev;
    }
    System.out.println();
  }

  static Node insertAtBeg(Node head) {
    Node newNode = new Node(0);
    newNode.next = head;
    head.prev = newNode;
    head = newNode;
    return head;
  }

  static void insertAtEnd(Node head){
    Node ptr=head;
    while(ptr.next!=null){
      ptr=ptr.next;
    }
    Node newNode=new Node(60);
    ptr.next=newNode;
    newNode.prev=ptr;
  }

    public static void main(String[] args) {
      Node head = new Node(10);
      Node ptr=head;
      for(int i=20; i<=50; i=i+10){
        Node newNode= new Node(i);
        ptr.next=newNode;
        newNode.prev=ptr;
        ptr=newNode;

      }
    printForward(head);
    printBackward(head);
    head=insertAtBeg(head);
    printForward(head);
    insertAtEnd(head);
    printForward(head);
    }
}