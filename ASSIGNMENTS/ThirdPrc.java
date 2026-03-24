package ASSIGNMENTS;
class PLL{
    Node head;
    Node tail;
    int size;

 class Node{
    Node next;
    int val;
    Node (int val){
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
        if(head==null){
            System.out.println("Invalid!");
        }
        temp.next = head;
        head = temp;
        size++;
    }

    void InsertAtAnyPosition(int indx, int val){
        if(indx==0){
            InsertAtHead(val);
            return;
        }
        if(indx==size){
            InsertAtTail(val);
            return;
        }
        if(indx>=size || indx<0){
            System.out.println("Invalid Occurence");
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

    void deleteAtHead(){
        if(head==null){
            System.out.println("invalid!");
        }
        head = head.next;
        size--;
    }

    void deleteAtAnyIndex(int indx){
        if(indx==0){
            deleteAtHead();
            return;
        }
        if(indx==0){
            System.out.println("Invalid!");
        }
        if(indx>=size || indx<0){
            System.out.println("Invalid Occurence");
        }
        Node temp = head;
        for(int i=1;i<=indx-1;i++){
            temp = temp.next;
        }
        if(temp.next==tail){
            tail = temp.next;
        }
        temp.next = temp.next.next;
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
        System.out.println("The Size Of LinkedList Is: "+size);
    }
  
}
public class ThirdPrc {
    public static void main(String[] args) {
        PLL list = new PLL();
        list.InsertAtTail(10);
        list.InsertAtTail(20);
        list.InsertAtTail(30);
        list.InsertAtTail(40);
        list.display();
        list.size();

        list.InsertAtHead(123);
        list.display();
        list.size();

        list.InsertAtAnyPosition(2, 44);
        list.display();
        list.size();

         list.deleteAtAnyIndex(3);
        list.display();
        System.out.println(list.tail.val);

    }
}
