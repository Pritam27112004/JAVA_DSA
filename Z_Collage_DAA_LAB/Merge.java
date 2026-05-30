import java.util.*;
class Merge{
    public static void mergeSort(int arr[],int si,int ei){
        if(si>=ei) return;
        int m  = si + (ei-si)/2;
        mergeSort(arr,si,m);
        mergeSort(arr,m+1,ei);
        merge(arr,si,m,ei);

    }
    public static void merge(int arr[],int si,int m,int ei){
        int temp[] = new int[ei-si+1];
        int i = si;
        int j = m+1;
        int k = 0;
        while(i<=m && j <=ei){
          if(arr[i]<=arr[j]) temp[k++] = arr[i++];
          else{
            temp[k++] = arr[j++];
        }
        }
        while(i<=m){
            temp[k++] = arr[i++];
        }
        while(j<=ei){
            temp[k++] = arr[j++];
        }
        i =si;
        for( k = 0;k<temp.length;k++){
            arr[i++] = temp[k];
        }
    }
    public static void main(String args[]){
        int arr[] = {1,3,4,2,1,5};
        mergeSort(arr,0,arr.length-1);
        for(int i = 0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}