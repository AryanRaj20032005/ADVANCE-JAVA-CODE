package HashTree;
//import java.util.TreeSet;
import java.util.TreeMap;
public class basic {
    public static void main(String[] args){
        // TreeSet<Integer> set = new TreeSet<>();        // set.add(20);
        // set.add(100);
        // set.add(-3);
        // set.add(-345);
        // set.add(67);
        // for(int ele : set){
        //     System.out.print(ele+" ");
        // }
        // System.out.println();

        TreeMap<String,Integer> map = new TreeMap<>();
        map.put("Raghav",79);
        map.put("Prachi",9);
        map.put("Aryan",89);
        map.put("Gaurav",59);
        map.put("King",39);
        map.put("queen",19);

        for(String key : map.keySet()){
            System.out.println(key+" "+map.get(key));
        }
    }
}
