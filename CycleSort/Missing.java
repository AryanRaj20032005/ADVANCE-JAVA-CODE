package CycleSort;

public class Missing {
    public static void main(String[] args) {
        int[] arr = {1,6,4,7,0,5,2};
        int n = arr.length;
        int totalsum = n*(n+1)/2;
        int arraysum = 0;
        for(int ele: arr){
            arraysum += ele;
        }
       System.out.println(totalsum - arraysum);
    }
}
