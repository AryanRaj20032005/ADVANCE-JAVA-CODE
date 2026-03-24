package LINKEDKIST;
class SLL{ // User Definr Data Structure
    Node head;
    Node tail;
    int size;
    void InsertAtTail(int val){
        Node temp = new Node(val);
        if(head == null) head = tail = temp;
        else{
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    void display(){
        Node temp = head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp = temp.next;
        }
        System.out.println();
    }
    void size(){
        System.out.println("Length of Linked List is : " + size);
    }
}
public class Implementation {
    public static void main(String[] args) {
      SLL list = new SLL();
      list.size();
      list.InsertAtTail(10); 
      list.InsertAtTail(20);
      list.InsertAtTail(30);
      list.display();
      list.size();
      list.InsertAtTail(40);
      list.InsertAtTail(50);
      list.display();
      list.size();
      list.InsertAtTail(22);
      list.display();
      list.size();

}
}
