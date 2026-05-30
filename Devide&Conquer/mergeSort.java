public class mergeSort {
    public static void mergedSortedArray(int arr[],int si,int ei){
        //base case
        if(si>=ei){
            return;
        }
       //job
       int mid = si + (ei-si)/2; //finding the mid
       //calling for left part
       mergedSortedArray(arr,si,mid);//left
       //calling for right part
       mergedSortedArray(arr,mid+1,ei);//right
       //merging both the array
       merge(arr,si,mid,ei);



    }
    public static void merge(int arr[],int si,int mid,int ei){
       //creating temporary array for storing the sorted array
       int temp[] = new int[ei-si+1];  //leftpart = si =0 ; right part ei = 5 ; array size = 5-0+1 = 6
       int i = si; //checking for left array
       int j = mid+1;//checking for right array
       int k = 0;//index for temp array
       while(i<=mid && j<=ei){
        if(arr[i]<=arr[j]){
            temp[k] = arr[i];
            i++;
        }else{
            temp[k] = arr[j];
            j++;
        }
        k++;
       }
       //for other left element
       //left
       while(i<=mid){
        temp[k++] = arr[i++];
       }
       //right
       while(j<=ei){
        temp[k++] = arr[j++];
       }
       //copying the temp array to the original array
       for(k=0,i=si;k<temp.length;k++,i++){
        arr[i] = temp[k];
       }
    }
    public static void main(String[] args) {
        int arr[]={6,3,9,5,2,8};
        mergedSortedArray(arr,0,arr.length-1);
    for(int i =0;i<arr.length;i++){
        System.out.print(arr[i]+" "); //2 3 5 6 8 9 
       }
    }

}