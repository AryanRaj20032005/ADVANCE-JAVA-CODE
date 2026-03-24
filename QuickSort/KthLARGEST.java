package QuickSort;
public class KthLARGEST {
    static int ans;
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+" ");
        }
        System.out.println();
    }
    public static void swap(int[] arr, int i, int j){
        int temp =arr[i];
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
            if(arr[i]<pivot) scount++;
        }
        int correctindx = lo+scount;
        swap(arr,mid,correctindx);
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
    public static void quickselect(int[] arr, int lo ,int hi, int k){
        if(lo>hi) return;
      int idx = partition(arr,lo,hi);
        if(idx==k-1){
        ans = arr[idx];
        return;
        }
        if(k-1<idx)quickselect(arr,lo,idx-1,k);
        else quickselect(arr,idx+1,hi,k);
    }
    public static void main(String[] args) {
        int[] arr = {4,9,7,1,2,6,5,8};
        int n = arr.length;
        print(arr);
        int k = 3;
        ans = -1;
        quickselect(arr,0,n-1,n-k+1);
        System.out.print(ans);
    }
}

