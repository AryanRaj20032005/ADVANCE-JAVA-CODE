package STACK;
import java.util.Stack;
public class underflow {
    public static void main(String[] args){
        Stack<Integer> ori = new Stack<>();
        ori.push(1);
        ori.push(2);
        ori.push(3);
        ori.push(4);
        ori.push(5);
        System.out.println(ori);
        ori.pop();
        System.out.println(ori);
        ori.pop();
        System.out.println(ori);
        ori.pop();
        System.out.println(ori);
        ori.pop();
        System.out.println(ori);
        ori.pop();
        System.out.println(ori);
        ori.pop();
    }
}
