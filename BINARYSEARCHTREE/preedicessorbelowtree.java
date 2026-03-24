package BINARYSEARCHTREE;
import java.util.*;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;    
    }
}
public class preedicessorbelowtree {

    public static Node predcessor(Node root, int target){
        Node curr = findNode(root, target);
        if(curr == null || curr.left == null)
        return null;

        Node pred = curr.left;
        while(pred.right!=null){
            pred = pred.right;
        }
        return pred;
    }

     public static void main(String[] args){
        Node a = new Node(6);
        Node b = new Node(2);
        Node c = new Node(10);
        Node d = new Node(1);
        Node e = new Node(3);
        Node f = new Node(9);
        Node g = new Node(11);
        Node h = new Node(5);
        Node i = new Node(7);
        Node j = new Node(4);
        Node k = new Node(8);
        
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;
        e.left = h; f.left = i;
        h.left = j; i.right = k;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Target Value: ");
        int target = sc.nextInt();

        Node pred = predcessor(a,target);

        if(pred != null)
        System.out.println("Predcessor =" + pred.val);
        else
        System.out.println("No Predcessor FOund");

    }
}
