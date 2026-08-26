package LinkedList;

class Node {// user defined data types
    int val;
    Node next;

    Node(int val) {
        this.val = val;
    }
}
// for add an element either in last or first
class Linkedlist {
    Node head; // null
    Node tail;// null
    int size=0;

    // add element first head
    void addAtHead(int val) {
        Node temp = new Node(val);
        if (head == null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;

        }
        size++;
    }
    void addAtTail(int val) {
        Node temp = new Node(val);
        if (tail == null) head = tail = temp;
        else {
            tail.next = temp;
            tail = temp;

        }
        size++;

    }
    void deleteAtHead() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        head = head.next;
        size--;
    }
    void display() {
        if (head == null) return;
        Node temp = head;
        while((temp!=null)){
            System.out.print(temp.val+ " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public void insert(int val,int idx) {
        if(idx < 0 || idx > size){
            System.out.println("Invalid Index");
        }
        else if (idx == 0) addAtHead(val);
        else if (idx == size) addAtTail(val);
        else{
            Node temp = head;
            for(int i=1;i<idx;i++){
                temp = temp.next;
            }
            Node t = new Node(val);
            t.next = temp.next;
            temp.next = t;
            size++;
        }
    }

    void delete(int idx){
        if (idx<0 || idx>=size) {
            System.out.println("Invalid index");
            return;
        }
        Node temp = head;
        for (int i=1;i<idx;i++){
            temp = temp.next;
        }
        temp.next = temp.next.next;// delete
        if (idx == size-1) tail = temp;
        size--;
    }
}
    public class LinkedListDataStructure {
        public static void main(String[] args) {
            Linkedlist ll = new Linkedlist();
            ll.addAtTail(10);
            ll.addAtTail(20);
            ll.addAtTail(30);
            ll.addAtTail(40);

            ll.display();

            ll.addAtHead(50);
            ll.display();

            ll.deleteAtHead();
            ll.display();

            System.out.println(ll.size);
            ll.insert(50,3);  ll.display();

            ll.delete(3); ll.display();
        }
    }