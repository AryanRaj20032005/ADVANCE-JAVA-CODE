package STACK;
import java.util.Stack;
public class insertatany {
    public static void main (String[] args){
        Stack<Integer> original = new Stack<>();
        original.push(10);
        original.push(20);
        original.push(30);
        original.push(40);
        System.out.println(original);

        int new_ele = 50;
        Stack<Integer> temp = new Stack<>();
        while(original.size()>0){
            temp.push(original.pop());
        }
        System.out.println(temp);
        original.push(new_ele);

      while(temp.size()>0){
        original.push(temp.pop());
      }
      System.out.println(original);
    }
}
