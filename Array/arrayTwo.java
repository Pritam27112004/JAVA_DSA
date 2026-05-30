// //performing linier search
// import java.util.*;
// public class arrayTwo {
//     public static void linearSearch(int number[],int key){
//         for(int i = 0; i<number.length;i++){
//             if(number[i]==key){
//                 System.out.println("Element is present at index "+i + "and the element is "+number[i]);
//             }
//         }
//     }
//     public static void main(String[] args) {
//         int number[] = {2,3,4,5,6,7,8,9};
//         int key = 9;
//         linearSearch(number,key);

//     }
// }

//finding largest number
import java.util.*;
public class arrayTwo {
    public static void largest(int num[]){
        int lar = Integer.MIN_VALUE; //-infinity 
        for(int i = 0;i<num.length;i++){
            if(num[i]>lar){
                lar = num[i];
            }
        }
        System.out.print("largest element is" +lar);
    }
    public static void main(String[] args) {
        int num[]= {1,2,3,4,10,6,7,8,9};
        largest(num);

    }
}