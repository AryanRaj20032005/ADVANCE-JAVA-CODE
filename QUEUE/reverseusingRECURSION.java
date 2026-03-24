package QUEUE;
import java.util.*;
public class reverseusingRECURSION {
    static  Queue<Integer> que = new LinkedList<>();

    static void print(){
        System.out.println(que);
    }

     public static void reversequeue(){
        Stack<Integer> st = new Stack<>();
        while(!que.isEmpty()){
            st.push(que.remove());
        }
        while(!st.isEmpty()){
            que.add(st.pop());
        }
     }
      public static void main(String[] args){
        que.add(1);
        que.add(2);
        que.add(3);
        que.add(4);
        que.add(5);
        print();
        //System.out.println(que);
        reversequeue();
        print();
    }
}
