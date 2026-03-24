package SLIDINGWINDOWS;

public class maxsumbesttc {
    public static void main(String[] args){
        int[] arr = {10,20,1,3,-40,80,10};
        int n = arr.length;
        int i = 0, k = 3, j = k-1, sum = 0, maxSum = 0;

        for(int a=0;a<=j;a++){ 
            sum += arr[a];
        }
        i++;j++;
        while(j<n){
            sum = sum - arr[i-1] + arr[j];
            maxSum = Math.max(maxSum,sum);
            i++; j++;
        }
        System.out.println(maxSum);
    }
}
