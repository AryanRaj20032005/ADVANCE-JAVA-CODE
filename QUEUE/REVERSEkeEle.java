package QUEUE;
import java.util.*;
public class REVERSEkeEle {
   public static void reverseK(Queue<Integer> q, int k){
        if(k > q.size() || k <= 0) return;
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<k;i++){
            st.push(q.remove());
        }

        while(!st.isEmpty()){
            q.add(st.pop());
        }

        int rem = q.size() - k;
        for(int i=0;i<rem;i++){
            q.add(q.remove());
        }
   }
    public static void main(String[] args){
        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        System.out.println(q);

        reverseK(q,3);
        System.out.println(q);
    }
}
