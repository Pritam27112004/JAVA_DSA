// public class selectionSort {
//     public static void main(String[] args) {
//          int arr[] = {5,2,3,1,4};
//          selectionSort(arr);
//          for(int i =0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//          }
//     }

//     public static void selectionSort(int[] arr) {
//         for(int i =0;i<arr.length-1;i++){
//             int minPos = i;
//             for(int j = i+1;j<arr.length;j++){
//                 if(arr[minPos]>arr[j]){
//                     minPos = j;
//                 }
//             }
//             //swap
//             int temp = arr[minPos];
//             arr[minPos] = arr[i];
//             arr[i] = temp;
//         }
//     }
// }


//selection sort in decreasing order

public class selectionSort {
    public static void main(String[] args) {
         int arr[] = {5,2,3,1,4};
         selectionSortDecreasing(arr);
         for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" "); //5,4,3,2,1
         }
    }

    public static void selectionSortDecreasing(int[] arr) {
        for(int i = arr.length-1;i>=1;i--){
            int minPos = i;
            for(int j = i-1;j>=0;j--){
                if(arr[minPos]<arr[j]){
                    minPos = j;
                }
            }
            //swap
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }
    }
}