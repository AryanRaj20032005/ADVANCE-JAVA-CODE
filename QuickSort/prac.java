package QuickSort;

public class prac {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static int partition(int[] arr , int lo ,int hi){
         int pivot = arr[lo];
        int pivotindx = lo;
        int smallercount = 0;
        for(int i=lo+1;i<=hi;i++){
            if(arr[lo]<pivot) smallercount++;
        }
        int correctindx = lo+smallercount;
        swap(arr,pivotindx,correctindx);
        int i = lo;
        int j = hi;
        while(i<correctindx && j>correctindx){
            if(arr[i]<pivot) i++;
            else if(arr[j]>pivot) j--;
            else if(arr[i]>pivot && arr[j]<pivot){
                swap(arr,i,j);
                i++;
                j--;
            }
        }
        return correctindx;
    }
    public static void quicksort(int[] arr, int lo ,int hi){
      int idx = partition(arr, lo ,hi);
      quicksort(arr,lo,idx-1);
      quicksort(arr,idx+1,hi);
    }
    public static void main(String[] args) {
        int[] arr = {4,2,7,3,9,8,1,0};
        int n = arr.length;
        print(arr);
        quicksort(arr,0,n-1);
        print(arr);
    }
}
