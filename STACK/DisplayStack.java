package STACK;
import java.util.Stack;
public class DisplayStack {
    public static void main(String[] args){
        Stack<Integer> st = new Stack<>();
        st.push(20);
        st.push(10);
        st.push(30);
        st.push(40);
        // while(!st.isEmpty()){
        //     System.out.println(st.pop());
        // }
        System.out.println(st);
    }
}
