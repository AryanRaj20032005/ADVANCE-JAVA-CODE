package BINARYTREE;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
public class MAX {
    public static void main(String[] args){
        Node a = new Node(1);
        Node b = new Node(41);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(6);
        Node f = new Node(5);
        Node g = new Node(100);
        Node h = new Node(20);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        e.left = h;
        c.left = g; c.right = f;

        System.out.println(max(a));
    }

    private static int max(Node root){
        if(root == null) return Integer.MIN_VALUE;
       // return Math.max(root.val,Math.max(max(root.left),max(root.right)));
       int a = root.val, b = max(root.left), c = max(root.right);
       return Math.max(a,Math.max(b,c));
    }
}
