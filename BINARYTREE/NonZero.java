package BINARYTREE;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
public class NonZero {
    public static void main(String[] args){
        Node a = new Node(1);
        Node b = new Node(41);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(6);
        Node f = new Node(5);
        Node g = new Node(10);
        Node h = new Node(20);

        a.left = b; a.right = c;
        b.left = d; b.right = e;
        e.left = h;
        c.left = g; c.right = f;

        System.out.println(nonzero(a));
    }

    private static int nonzero(Node root){
        if(root == null) return 1;
        if(String.valueOf(root.val).contains("0")){
        return nonzero(root.left) * nonzero(root.right);
        }
        else{
            return root.val * nonzero(root.left) * nonzero(root.right);
        }

    }
}
