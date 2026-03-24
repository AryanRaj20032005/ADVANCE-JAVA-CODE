package BINARYSEARCHTREE;
class TreeNode{
    int val;
    TreeNode left, right;
    TreeNode(int val){
        this.val = val;
    }
}
public class minmax {
   public static int findMin(TreeNode root){
        if(root == null) return 0;

   while(root.left != null){
         root = root.left;
   }
   return root.val;
}

public static int findMax(TreeNode root){
    if(root == null) return 0;

    while(root.right != null){
    root = root.right;    
    }
    return root.val;
}
    public static void main(String[] args){
       TreeNode a = new TreeNode(20);
       TreeNode b = new TreeNode(10);
       TreeNode c = new TreeNode(30);
       TreeNode d = new TreeNode(5);
       TreeNode e = new TreeNode(15);
       TreeNode f = new TreeNode (40);

       a.left = b; a.right = c;
       b.left = d; b.right = e;
       c.right = f;

       System.out.println("Minimum elements: " + findMin(a));
       System.out.println("Maximum elements: " + findMax(a));
    }
}
