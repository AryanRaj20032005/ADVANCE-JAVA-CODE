package STACK;
import java.util.Stack;
public class reversilyrecursion {
    public static void displayReverse(Stack<Integer> ori){
        if(ori.isEmpty()) return;
        int top = ori.pop();
        // System.out.println(top);
        displayReverse(ori);
        System.out.println(top);
        ori.push(top);
    }
    public static void main(String[] args){
        Stack<Integer> ori = new Stack<>();
        ori.push(1);
        ori.push(2);
        ori.push(3);
        ori.push(4);
        ori.push(5);
        displayReverse(ori);
    }
}
