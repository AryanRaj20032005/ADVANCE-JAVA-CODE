package ASSIGNMENTS;
class ALL{
    Node head;
    Node tail;
    int size;

    class Node{
        int val;
        Node next;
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
        if(head==null) head=tail=temp;
        else{
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void InsertAtMid(int ind, int val) throws Error{
        if(ind==size){
            InsertAtTail(val);
            return;
        }
        if(head==null){
            InsertAtHead(val);
            return;
        }
        if(ind>=size || ind<0){
            throw new Error("Invalid!");
        }
        Node temp = new Node(val);
        Node x = head;
        for(int i=1;i<=ind-1;i++){
            x = x.next;
        }
            temp.next = x.next;
            x.next = temp;
            size++;
    }

    void deleteAtHead() throws Error{
        if(head==null) throw new Error("Invalid");
        head = head.next;
        size--;
    }

    void deleteAtAnyIndx(int idx) throws Error{
        if(idx==0){
            deleteAtHead();
            return;
        }
        if(head==null) throw new Error("Invalid Error!");
        if(idx>=size || idx<0) throw new Error("Invalid Index!");
        Node temp = head;
        for(int i=1;i<=idx-1;i++){
            temp = temp.next;
        }
        if(temp.next==tail){
            tail=temp;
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
    System.out.println("The Size Of LL Is "+size);
}
}

public class SECONDPRAC {
    public static void main(String[] args) {
        ALL list = new ALL();
        list.InsertAtTail(11);
        list.InsertAtTail(12);
        list.InsertAtTail(13);
        list.InsertAtTail(14);
    
        // list.InsertAtHead(233);
        // list.display();
        // list.size();

        // list.InsertAtMid(2,234);
        //  list.display();
        // list.size();

        list.deleteAtAnyIndx(3);
        list.display();
        System.out.println(list.tail.val);
    }
}
