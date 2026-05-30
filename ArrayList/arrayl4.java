// import java.util.*;
// public class arrayl4 {
//     public static void main(String[] args) {
//         //creating 2d arrayList
//         ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
//         ArrayList<Integer> arr = new ArrayList<>();
//         arr.add(1);arr.add(2);
//         mainList.add(arr);
        
//         ArrayList<Integer> arr2  = new ArrayList<>();
//         arr2.add(3);arr2.add(4);
//         mainList.add(arr2);


//         //printing the lists
//         for(int i = 0;i<mainList.size();i++){
//             ArrayList <Integer> currentList = mainList.get(i);
//             for(int j =0;j<currentList.size();j++){
//                 System.out.print(currentList.get(j)+" ");
//                 //1 2 
//                 //3 4
//     }
//             System.out.println();

//         }
//     }
// }


import java.util.*;
public class arrayl4 {
    public static void main(String[] args) {
        //creating 2d arrayList
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        ArrayList<Integer> arr3 = new ArrayList<>();
        
        for(int i =1;i<=5;i++){
            arr.add(i);
            arr2.add(i*2);
            arr3.add(i*3);
        }
        mainList.add(arr); mainList.add(arr2); mainList.add(arr3);

        for(int k = 0;k<mainList.size();k++){
           ArrayList <Integer> currentList = mainList.get(k);
            for(int s =0;s<currentList.size();s++){
                System.out.print(currentList.get(s)+" ");
       }
       System.out.println();
//1 2 3 4 5 
// 2 4 6 8 10
// 3 6 9 12 15
   }
 }
}