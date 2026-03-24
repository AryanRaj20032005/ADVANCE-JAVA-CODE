package ASSIGNMENTS;
import java.util.Scanner;
class DMLL{
    Node head;
    Node tail;

   class Node {
        Node next;
        int val;
        Node(int val){
            this.val = val;
        }
    }

    int count = 0;
    void InsertAtTail(int val){
        Node temp = new Node(val);
        if(head==null) head=tail=temp;
        else{
            tail.next = temp;
            tail = temp;
        }
           count++;
    }

    void delete(){
        if(head==null || head.next == null) return;
        int mid = count/2;
        Node temp = head;
           for(int i=1;i<mid-1;i++){
            temp = temp.next;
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
}
public class DELETELEFTMIDDLE {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DMLL list = new DMLL();

        System.out.print("Enter The No. of Nodes: ");
        int n = sc.nextInt();

        System.out.println("Enter "+n+" Values: ");
        for(int i=0;i<n;i++){
            int val = sc.nextInt();
            list.InsertAtTail(val);
        }

        System.out.print("Linked List: ");
        list.display();

        list.delete();
        System.out.print("After Deleting Left Middle: ");
        list.display();

    }
    

}
