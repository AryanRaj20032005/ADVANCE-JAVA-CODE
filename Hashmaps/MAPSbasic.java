import java.util.HashMap;
public class MAPSbasic {
    public static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aryan",98);
        map.put("Himesh",12);
        map.put("Ayushi",78);
        map.put("Prachi",66);
        System.out.println(map);
        // System.out.println(map.containsKey("Ary"));
        // System.out.println(map.containsKey("Aryan"));
        // System.out.println(map.containsValue(98));
        // System.out.println(map.containsValue(00));
        map.put("Ayryan",100);
        System.out.println(map+ " " + map.size());
        map.put("Aryan",98);
        System.out.println(map.containsValue(98));
        map.remove("Aryan");
        System.out.println(map+ " "+map.size());
        map.remove("frahan");
        System.out.println(map.get("Prachi"));

    }
}
