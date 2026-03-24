import java.util.HashSet;
public class Basic {
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        // Tnsert TC -> O(1)
        set.add(20);
        set.add(100);
        set.add(10);
        System.out.println("Size is : "+set.size());
        set.add(-8);
        set.add(200);
        System.out.println("Size is : "+set.size());
        //System.out.println(set);
        // search - true / false : TC -> O(1)
        System.out.println(set.contains(50));
        set.add(50);
        System.out.println("Size is : "+set.size());
        System.out.println(set.contains(50));
    }
}
