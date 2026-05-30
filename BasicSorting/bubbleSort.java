// public class bubbleSort {
//     public static void bubblesort(int arr[]){
//        for(int turn = 0; turn<arr.length-1;turn++){
//         for(int i = 0;i<arr.length - 1 - turn;i++){
//           if(arr[i]>arr[i+1]){
//             int temp = arr[i];
//             arr[i] = arr[i+1];
//             arr[i+1] = temp;
//           }
//         }
//        }
//     }
//     public static void main(String[] args) {
//         int arr[] = {5,4,1,3,2};
//         bubblesort(arr);
//         for(int j =0;j<arr.length;j++){
//             System.out.print(arr[j]+" ");
//         }
        
//     }
// }

//optimised bubble sort approach for sorted array
// public class bubbleSort {
//     public static void bubblesort(int arr[]){
//         int swap = 0;
//        for(int turn = 0; turn<arr.length-1;turn++){
//         for(int i = 0;i<arr.length - 1 - turn;i++){
//           if(arr[i]>arr[i+1]){
//             int temp = arr[i];
//             arr[i] = arr[i+1];
//             arr[i+1] = temp;
//                       swap++;
//           }

//         }
//         if(swap==0){
//             System.out.println(swap);
//             break;
//         }
//        }
//     }
//     public static void main(String[] args) {
//         int arr[] = {1,2,3,4,5};
//         bubblesort(arr);
//         for(int j =0;j<arr.length;j++){
//             System.out.print(arr[j]+" ");
//         }
        
//     }
// }
// 0
// 1 2 3 4 5 


//bubble sort in decreasing order + optimising for sorted array 
public class bubbleSort {
    public static void bubblesortDecreasing(int arr[]){
         int swap =  0;
        for(int turn = 0 ; turn <arr.length - 1 ;turn++){
            
            for(int i = arr.length-1;i>=1+turn;i--){
                if(arr[i]>arr[i-1]){
                    int temp = arr[i];
                    arr[i] = arr[i-1];
                    arr[i-1] = temp;
                    swap++;
                }

            }
            if(swap == 0){
                System.out.println(swap);
                break;
            }
        }
        for(int k =0;k<arr.length;k++){
            System.out.print(arr[k]+" ");
        }
        
    }
    public static void main(String[] args) {
        // int arr[] = {3,6,2,1,8,7,4,5,3,1}; //8 7 6 5 4 3 3 2 1 1 
        // bubblesortDecreasing(arr);
        int arr[] = {5,4,3,2,1}; //8 7 6 5 4 3 3 2 1 1 
        bubblesortDecreasing(arr);

        
    }
}