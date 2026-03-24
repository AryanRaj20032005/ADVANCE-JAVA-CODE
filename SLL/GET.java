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
    if(indx>size || indx<0){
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
  int get(int indx) throws Error{
    if(indx==size-1) return tail.val;
    if(indx>=size || indx<0){
      throw new Error("ERROR AA GELLU");
    }
    Node temp = head;
    for(int i=1;i<=indx;i++){
      temp = temp.next;
    }
    return temp.val;
    }

   void set(int indx, int val) throws Error{
    if(indx==size-1){ 
      tail.val = val;
   }
   if(indx>=size || indx<0){
    throw new Error("Invalid Error!");
   }
   Node temp = head;
   for(int i=1;i<=indx;i++){
    temp = temp.next;
   }
   temp.val = val;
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
public class GET {
    public static void main(String[] args) {    
        SLL list = new SLL();
        list.InsertAtTail(10);
        list.InsertAtTail(20);
        list.InsertAtTail(30);
        list.InsertAtTail(40);
        list.InsertAtTail(50);
        // list.display();
        // list.InsertAtHead(100);
        // list.display();
        
        // list.insert(5,560);
        // list.display();

        System.out.println(list.get(3)); 
        System.out.println(list.get(4));
       // System.err.println(list.get(-1));
        list.display();

        //list.set(2,777);
        //list.display();
    }
}

