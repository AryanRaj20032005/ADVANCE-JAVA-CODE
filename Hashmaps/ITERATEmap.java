import java.util.HashMap;
public class ITERATEmap {
    public static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aryan",98);
        map.put("Himesh",12);
        map.put("Ayushi",78);
        map.put("Prachi",66);
        map.put("Radhe",1);
        //System.out.println(map);
      //  System.out.println(map.get("Aryan"));
        for(String key : map.keySet()){
            int val = map.get(key);
            System.out.println(key + " " +val);
        }
        System.out.println();
        for(int val : map.values()){
            System.out.println(val);
        }
        System.out.println();
        for(Object pair : map.entrySet()){
            System.out.println(pair);
        }
    }
}
