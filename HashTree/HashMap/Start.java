package HashTree.HashMap;
import java.util.HashMap;
import java.util.Map;
public class Start {
    public static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("India",120);
        map.put("China",150);
        map.put("US",30);
        map.put("Nepal",70);
        // System.out.println(map);
        // map.put("China",200);
        // System.out.println(map);
        
        //Search

        // if(map.containsKey("China")){
        //     System.out.println("present in the map");
        // }
        // else{
        //     System.out.println("not present in the map");
        // }
        // System.out.println(map.get("China"));
        // System.out.println(map.get("Indonesia"));

        int arr[] = {12,15,18};
        // for(int val : arr){
        //     System.out.print(val+" ");
        // }

        for(Map.Entry<String,Integer> e : map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        //remove
        map.remove("China");
        System.out.println(map);

    }
}
