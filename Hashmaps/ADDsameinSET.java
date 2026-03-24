import java.util.HashSet;
public class ADDsameinSET {
    public static void main(String[] args){
        HashSet<String> set = new HashSet<>();
        // set.add("Aryan");
        // set.add("raj");
        // System.out.println(set+" "+set.size());
        set.add("Aryan");
        set.add("Aryan");
        set.add("Aryan");
        set.add("Aryan");
        set.remove("Aryan");
        System.out.println(set+" "+set.size());
    }
}
