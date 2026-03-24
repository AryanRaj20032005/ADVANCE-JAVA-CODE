package ASSIGNMENTS;
class FLL{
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

    void insertatany(int indx, int val){
        if(indx==0){
            insertathead(val);
            return;
        }
        if(indx==size){
            insertattail(val);
            return;
        }
        if(indx>=size || indx<0){
            System.out.println("Invalid!");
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

    void delete(int indx){
        if(indx==0){
            System.out.println("invalid");
        }
        head = head.next;
        size--;
    }
    void deleteanyindex(int indx){
         if(indx==0){
            System.out.println("invalid");
        }
        if(indx>=size || indx<0){
            System.out.println("invalid");
        }
        Node x = head;
        for(int i=0;i<indx-1;i++){
            
        }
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
        System.out.println("The Size Of LL Is: "+size);
    }
}
public class FINAL {
    public static void main(String[] args) {
        FLL list = new FLL();
        list.insertattail(11);
        list.insertattail(12);
        list.insertattail(13);
        list.insertattail(14);
        list.display();
        list.size();
        list.insertathead(123);
        list.display();
        list.size();

        list.insertatany(2,34);
        list.display();
        list.size();

    }
}
