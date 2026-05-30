//doing iteration on hash map
import java.util.*;
public class iteration{
    public static void main(String args[]){
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("one",1);
        hm.put("two",2);
        hm.put("three",3);
        //doing iteration on hash map
        //using set we store all the key inside a set and then iterate over hash map for getting the values for each key inside set
        Set<String> keys = hm.keySet();
        System.out.println(keys); //[one, two, three]
        for(String k : keys){
            System.out.println("Key : "+ k +","+"values : "+ hm.get(k));
            // Key : one,values : 1
            // Key : two,values : 2
            // Key : three,values : 3
            
        }
    }
}
