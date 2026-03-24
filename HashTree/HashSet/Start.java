package HashTree.HashSet;
import java.util.HashSet;
import java.util.Iterator;
public class Start {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        // insert
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(1);
        System.out.println(set);

        // Search
        if(set.contains(1)){
            System.out.println("Set contains 1");
        }
        if(!set.contains(6)){
            System.out.println("set not contains 6");
        }

        // delete
        set.remove(1);
         if(!set.contains(1)){
            System.out.println("Set not contains 1");
        }

        // size
        System.out.println("Size of set is: "+ set.size());

        // Iteratot
        Iterator it = set.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
}
