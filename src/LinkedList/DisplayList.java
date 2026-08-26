package LinkedList;

import static java.lang.reflect.Array.get;

//class Node {
//    int val;
//    Node next;
//
//    Node(int val) {
//        this.val = val;
//    }

public class DisplayList {
    public static void display(Node head){
       Node temp = head;
       while(temp!= null) {
           System.out.print(temp.val + " ");
           temp = temp.next;
       }
        System.out.println();
    }
    public static void main(String[] args) {
        // 10 20 30 40 50
        Node a = new Node(10); // a.val = 10;
        Node b = new Node(20); //  b.val = 20;
        Node c= new Node(30); // c.val = 30;
        Node d = new Node(40); //  d.val = 40;
        Node e = new Node(50); // e.val = 50;

//        System.out.println(a.val); // 10
//        System.out.println(a.next); // null
        // Connect krenge (Link krenge)
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
//        display(a);
        System.out.println(get(a,4));
    }

    private static int get(Node head, int idx) {
        Node temp = head;
        for(int i=1;i<=idx;i++){
            temp = temp.next;
        }
        return temp.val;
    }
}
