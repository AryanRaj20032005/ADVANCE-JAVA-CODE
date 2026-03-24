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
public class PREDECESSOR {
    static Node prev = null;
    static Node predecessor = null;
    static Node successor = null;

    public static void inorder(Node root, int target){
        if(root==null) return;
        inorder(root.left,target);

        if(root.val == target){
            predecessor = prev;
        }
        if(prev != null && prev.val == target){
            successor = root;
        }
        prev = root;

        inorder(root.right,target);
    }
    public static void main(String[] args){
        Node a = new Node(50);
        Node b = new Node(30);
        Node c = new Node(70);
        Node d = new Node(20);
        Node e = new Node(40);
        Node f = new Node(60);
        Node g = new Node(80);
        
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Target Value: ");
        int target = sc.nextInt();

        inorder(a,target);

        if(predecessor != null) 
        System.out.println("Preedcessor: " + predecessor.val);
        else
        System.out.println("Prdeccessor: null");

        if(successor != null)
        System.out.println("Successor: " + successor.val);
        else
        System.out.println("Succesoor: Null");
    }
}
