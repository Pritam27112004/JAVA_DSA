//max sum of sub array
// public class maxSumSubArray {
//     public static void maxSumSubArray(int arr[]){
//         int maxSum = Integer.MIN_VALUE;
//         int curSum = 0;
//         for(int i = 0;i<arr.length;i++){
//             for(int j = i;j<arr.length;j++){
//                 curSum = 0;
//                 for(int k = i; k<= j;k++){
//                     //calculating summesion of each element in each array
//                     curSum += arr[k];
//                 }
//                 System.out.print(curSum + " ");
//                 if(curSum>maxSum){
//                     maxSum = curSum;
//                 }
                
//             }
//         }
//         System.out.println();
//         System.out.println("Maximum sum of subarray is "+maxSum);
//     }
//     public static void main(String[] args) {
//         int arr[] = {1,-2,6,-1,3};
//         maxSumSubArray(arr);

//     }
// }
//prefix sum method
// public class maxSumSubArray {
//     public static void maxSumSubArray(int arr[]){
//         int maxSum = Integer.MIN_VALUE;
//         int curSum = 0;
//         int prefix[]  = new int[arr.length];
//         //calculating prefix array
//         prefix[0] = arr[0];
//prefix array
//         for(int p = 1;p<arr.length;p++){
           //element of prefix = previous element of prefix array + current element of array
//             prefix[p]=prefix[p-1]+arr[p];
//         }
//calculating current sum and compairing with max sum
//         for(int i = 0;i<arr.length;i++){
//             int start = i;
//             for(int j = i;j<arr.length;j++){
//                 int end = j;
//                 curSum = 0;
//                 curSum = start == 0 ? prefix[end] : prefix[end] - prefix[start-1];
//                 if(curSum>maxSum){
//                     maxSum = curSum;
//                 }
//             }
//         }
//         System.out.println();
//         System.out.println("Maximum sum of subarray is "+maxSum);
//     }
//     public static void main(String[] args) {
//         int arr[] = {1,-2,6,-1,3};
//         maxSumSubArray(arr);

//     }
// }

//kaddans algo (Note if the array has all -ve elements then we need to add a special case -> sort the array and return arr[n-1]);
public class maxSumSubArray {
    public static void kadanes(int arr[]){
        int maxSum = Integer.MIN_VALUE;
        int curSum = 0;
        for(int i=0;i<arr.length;i++){
            curSum = curSum + arr[i];
            if(curSum<0){
                curSum = 0;
            }
            maxSum = Math.max(maxSum, curSum); //take the max value between max and cur 
        }
        System.out.println("Maximum sum of subarray is "+maxSum);
    }
    public static void main(String[] args) {
        int arr[] = {-2,-3,4,-1,-2,1,5,-3};
        kadanes(arr);

    }
}