package ASSIGNMENTS;
class LL{
    Node head;
    Node tail;
    int size;

   class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
   }

   void InsertAtTail(int val){
    Node temp = new Node(val);
    if(head==null) head=tail=temp;
    else{
        tail.next = temp;
        tail = temp;
    }
    size++;
   }

   void InsertAtHead(int val){
    Node temp = new Node(val);
    if(head==null) head=tail=temp;
    else{
        temp.next = head;
        head = temp;
    }
    size++;
   }

   void InsertAtMid(int indx, int val){
    if(head==null){
        InsertAtHead(val);
        return;
    }
    if(indx==size){
        InsertAtTail(val);
        return;
    }
    if(indx>size || indx<0){
        System.out.println("Invalid Index");
    }
    Node temp = new Node(val);
    Node x = head;
    for(int i=1;i<indx-1;i++){
        x = x.next;
    }
        temp.next = x.next;
        x.next = temp;
        size++;
   }

   void deleteAtHead(int val) throws Error{
    if(head==null) throw new Error("Invalid!");
    head = head.next;
    size--;
   }

   void deleteAtAnyPos(int indx) throws Error{
    if(indx==0){
        deleteAtHead();
        return;
    }
    if(head==null) throw new Error("Invalid!");
    if(indx>=size || indx<0) throw new Error("Invalid!");
    Node temp = head;
    for(int i=1;i<=indx-1;i++){
        temp = temp.next;
    }
    if(temp.next==tail){
         tail = temp;
   }
   temp.next = temp.next.next;
}

   void display(){
    Node temp = head;
    while(temp!=null){
        System.out.println(temp.val+" ");
        temp = temp.next;
    }
   }
   void size(){
    System.out.println("The size of LL is "+size);
   }
}
public class IMPLEMENTATION {
    public static void main(String[] args) {
        LL list = new LL();
        list.InsertAtTail(11);
        list.InsertAtTail(12);
        list.InsertAtTail(13);   
        list.InsertAtTail(14);
        // list.display();
        // list.size();
        // list.InsertAtHead(123);
        // list.display();
        // list.size();

        list.deleteAtHead();
        list.display();
    }
}
