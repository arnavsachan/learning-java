package DSA_oriented;
import java.util.*;

public class merge_sort {
    static void merge(int arr[],int low,int mid,int high){
        int i = low;
        int j= mid+1;
        int k =low;
        int b[]=  new int[1000];
        while(i<=mid && j<=high){
            if(arr[i]<=arr[j]){
                b[k] = arr[i];
                i++;
            }
            else{
                b[k] = arr[j];
                j++;
            }
            k++;
        }
        if(i>mid){
            while(j<=high){
                b[k]= arr[j];
                j++;
                k++;
            }
        }
        else{
            while(i<=mid){
                b[k] = arr[i];
                k++;
                i++;
            }

        }
        for(int p =low;p<high;p++){
            arr[p] = b[p];
        }
    }
    static void mergesort(int arr[],int low,int high){
        if(low<high){
            int mid  = (low+high)/2;
            mergesort(arr,low,mid);
            mergesort(arr,mid+1,high);
            merge(arr,low,mid,high);

        }
    }
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println(Arrays.toString(arr));
        mergesort(arr,0,n-1);
        System.out.println(Arrays.toString(arr));

    }
}
