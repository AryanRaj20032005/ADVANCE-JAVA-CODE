package BINARYTREE;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
public class MIN {
    public static void main(String[] args){
        Node a = new Node(1);
        Node b = new Node(41);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(6);
        Node f = new Node(5);
        Node g = new Node(0);
        Node h = new Node(20);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        e.left = h;
        c.left = g; c.right = f;

        System.out.println(min(a));
    }

    private static int min(Node root){
        if(root == null) return Integer.MAX_VALUE;
        int a = root.val;
        int b = min(root.left);
        int c = min(root.right);
        return Math.min(a,Math.min(b,c));
    }
}
