public class quickSort {
    public static void quickSortAlgo(int arr[],int si,int ei){
       //base case
       if(si>=ei){
        return;
       }
       
       //finding pivot - last element
       //partition on the basis of piviot
       int pix = partition(arr,si,ei); //--it will return partition index
       //again calling quick sort for smaller parts in a recursive manner
       quickSortAlgo(arr,si,pix-1); //left
       quickSortAlgo(arr,pix+1,ei); //right

    }
    public static int partition(int arr[],int si,int ei){
       //taking the piviot--last element of the array
       int piviot = arr[ei];
       int i = si-1; //make place for swapping for those elements which are smaller than pivot
    //    int j = si;//compare each element
    for(int j = si;j<ei;j++){
        if(arr[j]<= piviot){
            i++;
            //swap
            int temp = arr[j];
            arr[j] = arr[i];
            arr[i] = temp;
        }
    }
    //piviot ke proper place e nie asa
    i++;
    int temp = piviot;
    arr[ei]= arr[i]; 
    arr[i] = temp;
    return i; //index of piviot


    }
    public static void main(String[] args) {
        int arr[] = {6,3,9,8,2,5};
        quickSortAlgo(arr,0,arr.length-1);
        for(int k =0;k<arr.length;k++){
            System.out.print(arr[k]+" ");//2 3 5 6 8 9 
        }

    }
}