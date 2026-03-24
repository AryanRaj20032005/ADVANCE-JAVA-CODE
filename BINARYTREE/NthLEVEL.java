package BINARYTREE;
import java.util.*;
class Node{
    int val;
    Node left;
    Node right;

    Node(int val){
        this.val = val;
    }
}

public class NthLEVEL {
    static int n;
    private static void nTHLevel(Node root, int level){
        if(root == null) return;
        if(level==n) System.out.print(root.val+" ");
        nTHLevel(root.left,level+1);
        nTHLevel(root.right,level+1);
    }
     public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        Node f = new Node(6);
        Node g = new Node(7);
        Node h = new Node(8);
        Node i = new Node(9);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.left = f; c.right = g;
        g.left = h; g.right = i;

        System.out.print("Enter N : ");
        n = sc.nextInt(); 
        nTHLevel(a,0);
    }
}
