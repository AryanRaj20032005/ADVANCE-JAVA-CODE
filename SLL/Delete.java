package SLL;
class DLL{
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

    void InsertAtMid(int indx, int val){
       if(indx==0){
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
       for(int i=0;i<indx-1;i++){
        x = x.next;
       }
       temp.next = x.next;
       x.next = temp;
       size++;
    }

    void deleteAtHead() throws Error{
        if(head==null) throw new Error("List Is Empty");
        head = head.next;
        size--;
    }

    void delete(int idx) throws Error{
        if(idx==0){
            deleteAtHead();
            return;
        }
        if(head==null) throw new Error("List is Empty");
        if(idx<0 || idx>=size) throw new Error("invalid Index");
        Node temp = head;
        for(int i=1;i<=idx-1;i++){
        temp = temp.next;
    }
    if(temp.next==tail){
        tail = temp;
    }
    temp.next = temp.next.next;
    size--;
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
        System.out.println("The size of Linked List is "+size);
    }
}
public class Delete {
    public static void main(String[] args) {
        DLL list = new DLL();
        list.InsertAtTail(10);
        list.InsertAtTail(23);
        list.InsertAtTail(43);
        list.InsertAtTail(67);
        list.display();

        // list.InsertAtHead(100);
        // list.display();

        // list.size();

        // list.InsertAtMid(2,99);
        // list.display();
        // list.size();

        // list.deleteAtHead();
        // list.display();
        // list.size();

       // list.delete(1);
        list.delete(3);
        list.display();
        System.out.println(list.tail.val);


    }
}
