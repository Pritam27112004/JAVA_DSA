// public class countingSort {
//     public static void countingSortArr(int arr[]){
//       int largestElement = Integer.MIN_VALUE;
//       for(int i = 0;i<arr.length;i++){
//         if(arr[i]>largestElement){
//             largestElement = Math.max(largestElement,arr[i]);
//         }
//       }
//       int[] count = new int[largestElement+1]; //as we ar starting from 0
//       for(int i =0;i<arr.length;i++){
//         count[arr[i]]++;
//       }
//       //sorting
//       int j = 0;
//       for(int i =0;i<count.length;i++){
//         while(count[i]>0){
//             arr[j] = i;
//             j++;
//             count[i]--;
//         }
//     }
//       for(int i =0;i<arr.length;i++){
//         System.out.print(arr[i]+" ");
//       }
//     }
//     public static void main(String[] args) {
//         // int arr[] = {5,4,1,3,2};
//         //countingSortArr(arr); //1,2,3,4,5
//         int arr[] = {1,4,1,3,2,4,3,7};
//         countingSortArr(arr); //1,1,2,3,3,4,4,7
//     }
// }

//conting sorting in reverse order
public class countingSort {
    public static void countingSortArrDecreasing(int arr[]){
      int largestElement = Integer.MIN_VALUE;
      for(int i = 0;i<arr.length;i++){
        if(arr[i]>largestElement){
            largestElement = Math.max(largestElement,arr[i]);
        }
      }
      int[] count = new int[largestElement+1]; //as we ar starting from 0
      for(int i =0;i<arr.length;i++){
        count[arr[i]]++;
      }
      //sorting
      int j = 0;
      for(int i =0;i<count.length;i++){
        while(count[i]>0){
            arr[j] = i;
            j++;
            count[i]--;
        }
    }
      for(int i =0;i<arr.length;i++){
        System.out.print(arr[i]+" ");
      }
    }
    public static void main(String[] args) {
        // int arr[] = {5,4,1,3,2};
        //countingSortArr(arr); //1,2,3,4,5
        int arr[] = {1,4,1,3,2,4,3,7};
        countingSortArrDecreasing(arr); //1,1,2,3,3,4,4,7
    }
}