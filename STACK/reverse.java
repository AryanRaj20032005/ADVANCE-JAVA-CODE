package STACK;
import java.util.Stack;
public class reverse {
    public static void main(String[] args){
        Stack<Integer> st_original = new Stack<>();
        st_original.push(1);
        st_original.push(5);
        st_original.push(10);
        st_original.push(20);
        System.out.println(st_original);

        Stack<Integer> st_reverse = new Stack<>();
        while(!st_original.isEmpty()){
            // int element = st_original.pop();
            // st_reverse.push(element);

            st_reverse.push(st_original.pop());
        }
        System.out.println(st_reverse);
    }
}
