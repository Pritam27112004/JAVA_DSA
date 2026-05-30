class Quick{
    public static int pivot(int arr[],int si,int ei){
        int piv = arr[ei];
        int k = si-1;
        for(int i = si;i<ei;i++){
           if(arr[i]<=piv){
            k++;
            int temp = arr[i];
            arr[i] = arr[k];
            arr[k] = temp;
           }
        }
        k++;
        int temp = arr[k];
        arr[k] = piv;
        arr[ei] = temp;
        return k;
    }
    public static void quickSort(int[] arr,int si,int ei){
        if(si>=ei) return;
        int p = pivot(arr,si,ei);
        quickSort(arr,si,p-1);
        quickSort(arr,p+1,ei);

    }
    public static void main(String args[]){
       int arr[] = {2,1,4,5,3};
       quickSort(arr,0,arr.length-1);
       for(int i = 0;i<arr.length;i++){
        System.out.println(arr[i]);
       }
    }
}