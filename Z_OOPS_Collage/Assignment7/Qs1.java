//[1]Develop a utility class that provides methods for merging and sorting multiple
//ArrayLists efficiently.
import java.util.*;
class Qs1{
    public static ArrayList<Integer> merge(ArrayList<Integer> arr1,ArrayList<Integer> arr2){
        ArrayList<Integer> arr = new ArrayList<>();
        arr.addAll(arr2);
        arr.addAll(arr1);
        Collections.sort(arr);
        return arr;
    }
    public static void main(String args[]){
        ArrayList<Integer> arr1 = new ArrayList<>();
        ArrayList<Integer> arr2 = new ArrayList<>();
        arr1.add(2);
        arr1.add(1);
        arr1.add(5);
        arr2.add(7);
        arr2.add(2);
        arr2.add(1);
        System.out.println(arr1);//[2, 1, 5]
        System.out.println(arr2);//[7, 2, 1]

        ArrayList<Integer> arr3 = merge(arr1,arr2);
        System.out.println(arr3); //[1, 1, 2, 2, 5, 7]

    }
}