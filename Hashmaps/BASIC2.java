import java.util.HashSet;
public class BASIC2{
    public static void main(String[] args){
    HashSet<Integer> set = new HashSet<>();
    // Insert : TC = O(1)
        set.add(20);
        set.add(100);
        set.add(10);
        set.add(-8);
        set.add(200);
        System.out.println(set+" "+set.size());
        set.remove(100);
        System.out.println(set+" "+set.size());
        set.remove(50);
        System.out.println(set+" "+set.size());
        Object[] arr = set.toArray();
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
