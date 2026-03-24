package ASSIGNMENTS;
class ALL{
    Node head;
    Node tail;
    int size;

    class Node{
        Node next;
        int val;
        Node(int val){
            this.val = val;
        }
    }

    void insertattail(int val){
    Node temp = new Node(val);
    if(head==null) head=tail=temp;    
    else{
        tail.next = temp;
        tail = temp;
    }
    size++;
    }

    void insertathead(int val){
        Node temp = new Node(val);
        if(head==null) head=tail=temp;
        else{
             temp.next = head;
             head = temp;
        }
        size++;
    }

    void insertatanypos(int indx, int val){
        if(indx==0) 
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
        System.out.println("The Size Of Linked List Is: "+size);
    }
}
public class Again {
    public static void main(String[] args) {
        ALL list = new ALL();
        list.insertattail(11);
        list.insertattail(12);
        list.insertattail(13);
        list.insertattail(14);
        list.display();
        list.size();

    }
}
