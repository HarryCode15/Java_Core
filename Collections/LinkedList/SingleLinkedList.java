
public class SingleLinkedList {

    public static void main(String[] args) {
        SingleLinkedList list = new SingleLinkedList();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        System.out.println("After inserting at end.");
        list.display();

        list.insertAtBegining(5);
        System.out.println("After inserting at begining.");
        list.display();

        list.delete(20);
        System.out.println("After deleting 20.");
        list.display();
    }

    static class Node {

        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node head;

    public void insertAtEnd(int data){
        Node newNode = new Node(data);

        if(head == null){
            head = newNode;
            return;
        }

        Node temp = head;
        while(temp.next!=null){
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // insert in begining
    public void insertAtBegining(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // delete data
    public void delete(int key){
        // if list is empty
        if(head == null){
            System.out.println("List is empty!!");
            return;
        }

        // Heaads needs to be removed
        if(head.data == key){
            head = head.next;
            return;
        }

        Node temp = head;

        while(temp.next !=null && temp.next.data!=key){
            temp = temp.next;
        }

        if(temp.next == null){
            System.out.println("Value not found");
        }else{
            temp.next = temp.next.next;
        }
    }

    public void display(){
        Node temp = head;

        while(temp !=null){
            System.out.println(temp.data+" -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}
