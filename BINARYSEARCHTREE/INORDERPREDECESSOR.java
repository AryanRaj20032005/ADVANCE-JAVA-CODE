package BINARYSEARCHTREE;
import java.util.*;
class Node{
    int val;
    Node left;
    Node right;
    Node (int val){
        this.val = val;
    }
}
public class INORDERPREDECESSOR {

   static List<Integer> inorderList = new ArrayList<>();

    public static void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        inorderList.add(root.val);
        inorder(root.right);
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

        inorder(a);
        System.out.println("Inorder Traversal: " + inorderList);

        int index = -1;
        
        for(int i=0;i<inorderList.size();i++){
            if(inorderList.get(i)==target){
                index = i;
                break;
            }
        }

        if(index == -1){
            System.out.println("Target Not Found");
            return;
        }

        if(index == 0){
            System.out.println("Prdecesor: null");
        }
        else{
            System.out.println("Predecessor " + inorderList.get(index-1));
        }

        if(index == inorderList.size()-1){
            System.out.println("Successor: null");
        }
        else{
            System.out.println("Successor: " + inorderList.get(index+1));
        }
    }
}
