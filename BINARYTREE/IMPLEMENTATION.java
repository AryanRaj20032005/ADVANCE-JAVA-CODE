package BINARYTREE;
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        this.val = val;
    }
}
public class IMPLEMENTATION {
    public static void main(String[] args){
        TreeNode a = new TreeNode(1);  // a is the root
        TreeNode b = new TreeNode(4);
        TreeNode c = new TreeNode(3);
        TreeNode d = new TreeNode(2);
        TreeNode e = new TreeNode(6);
        TreeNode f = new TreeNode(5);
        
        a.left = b; a.right = c;
        b.left = d; b.right = e;
        c.right = f; 

        TreeNode g = new TreeNode(10);
        TreeNode h = new TreeNode(20);
        c.left = g;
        e.right = h;

        // e.val = 90;
        // a.left.right.val = 90; // e = 90

        // System.out.println(b.val);
        // System.out.println(a.left.val);
        // System.out.println(e.val);
        //System.out.println(a.left.right.val);
        a.left = null;
        display(a);
    }
    private static void display(TreeNode root){
        if(root == null) return;  // base case
        System.out.print(root.val+" "); //self
        display(root.left); // left SubTree
        display(root.right); // right SubTree
    }
}
