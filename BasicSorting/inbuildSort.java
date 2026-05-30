// //using inbuild sorting function
// import java.util.Arrays;
// public class inbuildSort {
//     public static void main(String[] args) {
//         // int arr[] = {2,4,1,3,5};
//         // Arrays.sort(arr);
//         int arr[] = {2,3,1,5,4};
//         Arrays.sort(arr,0,3);//1,2,3,5,4
//         for(int i =0;i<arr.length;i++){
//             System.out.print(arr[i]+" ");
//         }

//     }
// }


//sorting in reverse order
import java.util.Arrays;
import java.util.Collections;
public class inbuildSort {
    public static void main(String[] args) {
    //    int arr[] {2,3,1,5,4}; on this , the function will not work
    //    Integer arr[] = {2,3,1,5,4};//only work on object data type not on premitive data type
    //     Arrays.sort(arr,Collections.reverseOrder());//5,4,3,2,1
    Integer arr[] = {2,3,1,5,4};
    Arrays.sort(arr,1,4,Collections.reverseOrder());//2,5,3,1,4
        for(int i =0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }

    }
}