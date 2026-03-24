package LINKEDKIST;
class SLL{
   private  Node head;
   private Node tail;
   private  int size;

    void InsertAtTail(int val){
        Node temp = new Node(val);
        if(head==null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
          size++;
    }
    void InsertAtHead(int val){
        Node temp = new Node(val);
        if(head == null) head = tail = temp;
        else{
            temp.next = head;
            head = temp;
        }
          size++;
    }

      void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void size(){
        System.out.println("Length of Linked List is : "+ size);
    }
}
  
public class INSERTATBEG {
    public static void main(String[] args) {
        SLL list = new SLL();
        list.InsertAtTail(10);
        list.InsertAtTail(20);
        list.InsertAtTail(30);
        list.InsertAtTail(40);
        list.InsertAtTail(50);
        list.display();
        list.InsertAtTail(60);
        list.display();
        list.InsertAtHead(80);
        list.display();  
        // System.out.println(list.head.val);
        list.size();
    }
}

