//finding majority element inside an array
import java.util.*;
public class Qs{
    public static void main(String args[]){
        int arr[] = {1,3,2,5,1,3,1,5,1};
        HashMap<Integer,Integer> hm = new HashMap<>();
        //updating the frequency of each array element in the array
        for(int i = 0;i<arr.length;i++){
            //checking whether the key is present inside the hashmap -> update the frequency
            
            // if(hm.containsKey(arr[i])){
            //     hm.put(arr[i],hm.get(arr[i])+1);
            // }else{
            //     hm.put(arr[i],1);
            // }
            hm.put(arr[i], hm.getOrDefault( arr[i]  , 0) + 1);
        }
        //Set<Integer> keySet = hm.keySet();
        // for(Integer key : keySet){
        for(Integer key : hm.keySet()){
            if(hm.get(key)>arr.length/3){
                System.out.print(key + " "); //1
            }
        }
    }
}