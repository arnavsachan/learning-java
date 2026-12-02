package DSA_oriented;

import java.util.Arrays;
import java.util.Scanner;

public class Quick_sort {
    static  int comparison =0;
    static  int recursivecount =0;
    static  int partiton(int arr[],int low,int high){
        int idx = low-1;
        int piv = arr[high];
        for(int i =low;i<high;i++){
            comparison++;
            if(arr[i]<=piv){

                idx++;
                int temp = arr[i];
                arr[i] = arr[idx];
                arr[idx]= temp;
            }
        }
        idx++;
        int temp = arr[idx];
        arr[idx] = arr[high];
        arr[high]= temp;
        return idx;
    }
    static void quicksort(int arr[],int low,int high){
        if(low<high){
            recursivecount++;
            int q = partiton(arr,low,high);
            quicksort(arr,low,q-1);
            quicksort(arr,q+1,high);

        }
    }
  public   static void main(String[] args) {
        Scanner sc=  new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
      System.out.println(Arrays.toString(arr));
        quicksort(arr,0,n-1);

      System.out.println(Arrays.toString(arr));
      System.out.println(comparison);
      System.out.println(recursivecount);



    }
}
