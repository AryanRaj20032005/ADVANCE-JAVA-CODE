package QUEUE;
import java.util.*;
public class ODDSTORE {
    static Queue<Integer> que;
    static Queue<Integer> newQue;
    static void removeOdd(){
        newQue = new LinkedList<>();
        while(!que.isEmpty()){
            newQue.add(que.remove());
            if(!que.isEmpty()){
            que.remove();
        }
    }  
        que = newQue;
}
    public static void main(String[] args){
        que = new LinkedList<>();
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        que.add(60);
        que.add(70);
        que.add(80);
        que.add(90);
        que.add(100);
        System.out.println(que);
        removeOdd();
        System.out.println(que);
    }
}
