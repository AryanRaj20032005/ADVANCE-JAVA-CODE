package STACK;
import java.util.Stack;
public class basic {
    public static void main(String[] args){
        Stack<Integer> st = new Stack();
        System.out.println(st.isEmpty());
        st.push(1);
        st.push(5);
        st.push(10);
        st.push(20);
        System.out.println(st.isEmpty());
        System.out.println(st.size());
        // System.out.println(st);
        // System.out.println(st.peek());
        // System.out.println(st.pop());
        // System.out.println(st.pop());
        // System.out.println(st.size());
        // st.push(10);
        // st.push(20);
        // to acces first element inserted in stack
        while(st.size()>1){
            st.pop();
        } 
        // now size become 1
        System.out.println(st.peek());
    }
}
