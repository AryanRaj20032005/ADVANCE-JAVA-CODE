package LINKEDKIST;
class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
    }
}
public class listnodesec {
    public static void print(Node head){
         Node temp  = head;
        while(temp!=null){
            System.out.println(temp.val);
            temp = temp.next;
        }

    }
    public static void main(String[] args) {
        Node a = new Node(10);
        Node b = new Node(23);
        Node c = new Node(33);
        Node d = new Node(44);
        Node e = new Node(77);
        Node f = new Node(87);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        print(a);
        // Node temp = a;
        // for(int i=1;i<=7;i++){
        //     System.out.println(temp.val);
        //     temp = temp.next;
        // }

        // Node temp = a;
        // System.out.println(temp.val);
        // temp = temp.next;
        // System.out.println(temp.val);

        // System.out.println(a.val);
        // System.out.println(a.next.val);
        // System.out.println(a.next.next.val);
        // System.out.println(a.next.next.next.val);
        // System.out.println(a.next.next.next.next.val);
        // System.out.println(a.next.next.next.next.next.val);


    }
}
