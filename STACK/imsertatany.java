package STACK;
import java.util.Stack;
public class imsertatany {
    public static void main(String[] args){
        Stack<Integer> ori = new Stack<>();
        ori.push(10);
        ori.push(20);
        ori.push(30);
        ori.push(40);        
        System.out.println(ori);

        int new_ele = 50;
        int pos = 2;
        Stack<Integer> temp = new Stack<>();
        while(ori.size()>=pos){
            temp.push(ori.pop());
        }
        ori.push(new_ele);
        while(temp.size()>0){
            ori.push(temp.pop());
        }
        System.out.println(ori);
    }
}
