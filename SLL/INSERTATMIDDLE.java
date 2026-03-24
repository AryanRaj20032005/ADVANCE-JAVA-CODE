package SLL;
class SLL{
 private Node head;
 private Node tail;
 private int size;

 class Node{
  int val;
  Node next;
  Node(int val){
    this.val = val;
  }
 }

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
    if(head==null) head = tail = temp;
    else{
        temp.next = head;
        head = temp;
    }
    size++;
  }
  void insert(int indx, int val){
    if(indx==0){
        InsertAtHead(val);
        return;
    }
    if(indx==size){
    InsertAtTail(val);
    return;
    }
    if(indx>size){
        System.out.println("Invalid Index!");
        return;
    }
    Node temp = new Node(val);
    Node x = head;
    for(int i=0;i<indx-1;i++){
        x = x.next;
    }
    // insertion
    temp.next = x.next;
    x.next = temp;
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
    System.out.println("The Size Of Linked List is: " + size);
}

}
public class INSERTATMIDDLE {
    public static void main(String[] args) {    
        SLL list = new SLL();
        list.InsertAtTail(10);
        list.InsertAtTail(20);
        list.InsertAtTail(30);
        list.InsertAtTail(40);
        list.InsertAtTail(50);
        list.display();
        list.InsertAtHead(100);
        list.display();
        
        list.insert(6,560);
        list.display();
         
    }
}

