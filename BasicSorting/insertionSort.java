//insertion sort
// public class insertionSort {
//     public static void main(String[] args) {
//       int arr[] = {5,4,1,2,3};
//       insertionSort(arr);



//     }

//     public static void insertionSort(int[] arr) {

//       for(int i =1;i<arr.length;i++){
//          int curEle = arr[i];
//          int preEle = i-1;
//          //finding out correct position to insert
//          while(preEle >= 0 && arr[preEle] > curEle){
//             arr[preEle+1] = arr[preEle];
//             preEle--;
//          }
//          //insertion
//          arr[preEle+1] = curEle;
//       }
//       for(int i =0;i<arr.length;i++){
//         System.out.print(arr[i]+" ");
//       }
//     }
// }

//insertion sort in decrasing order
public class insertionSort {
    public static void main(String[] args) {
      int arr[] = {5,4,1,2,3};
      insertionSort(arr);
      for(int i =0;i<arr.length;i++){
        System.out.print(arr[i]+" "); //5,4,3,2,1
      }


    }

    public static void insertionSort(int[] arr) {

      for(int i =arr.length-2;i>=0;i--){
         int curEle = arr[i];
         int preEle = i+1;
         //finding out correct position to insert
         while(preEle < arr.length && arr[preEle] > curEle){
            arr[preEle-1] = arr[preEle];
            preEle++;
         }
         //insertion
         arr[preEle-1] = curEle;
      }
    }
}