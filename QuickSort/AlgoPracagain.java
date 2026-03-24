package QuickSort;
public class AlgoPracagain {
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
    public static int partition(int[] arr, int lo, int hi){
        int mid = (lo+hi)/2;
        int pivot = arr[mid];
        int pivotidx = mid;
        int scount = 0;
        for(int i=lo+1;i<=hi;i++){
            if(i==mid) continue;
            if(i<pivot) scount++;
        }
        int correctidx = lo+scount; 
        swap(arr,pivotidx,correctidx);
        int i = lo;
        int j = hi;
        while(i<correctidx && j>correctidx){
            if(arr[i]<pivot) i++;
            else if(arr[j]>pivot) j--;
            else if(arr[i]>pivot && arr[j]<pivot){
                swap(arr,i,j);
                i++;
                j--;
            }
        }
        return correctidx;
    }
    public static void quickSort(int[] arr, int lo, int hi){
        while(lo>=hi) return;
     int idx = partition(arr,lo,hi);
     quickSort(arr,lo,idx-1);
     quickSort(arr,idx+1,hi);
    }
    public static void main(String[] args) {
        int[] arr = {4,9,7,1,2,3,6,5,8};
        int n = arr.length;
        print(arr);
        quickSort(arr,0,n-1);
        print(arr);
    }
}
