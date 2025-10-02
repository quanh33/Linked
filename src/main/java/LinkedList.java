

public class LinkedList {
    Node head;
    static class Node {
        int data;
        Node next;


        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public void insertAtBeginning(int data) {
        Node newNodeBegin = new Node(data);
        newNodeBegin.next = head;
        head = newNodeBegin;
    }

    public void insertAtEnd(int data) {
        Node newNodeEnd = new Node(data);
        if (head == null){
            head = newNodeEnd;
            return;
        }
        newNodeEnd.next = null;
        Node lastNode = head;
        while (lastNode != null){
            lastNode = lastNode.next;
        }
        lastNode.next = newNodeEnd;
        return;
//        Node current = head;
//        while (current.next != null) {
//            current = current.next;
//        }
//        current.next = newNodeEnd;

    }

    public void printLinkedList(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        list.head = node1;
        list.head.next = node2;
        node2.next = node3;

        list.insertAtBeginning(0);
        list.insertAtEnd(4);
        System.out.println("danh sach cac phan tu: ");
        while (list.head != null) {
            System.out.print(list.head.data + " ");
            list.head = list.head.next;
        }
    }
}
