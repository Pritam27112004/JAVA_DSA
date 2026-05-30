//using linked hashmap
import java.util.*;
public class LinkedHM{
    public static void main(String args[]){
        LinkedHashMap<String,Integer> lhm = new LinkedHashMap<>();
        lhm.put("India",100);
        lhm.put("USA",129);
        lhm.put("UK",111);
        System.out.println(lhm); //{India=100, USA=129, UK=111}
        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("India",100);
        hm.put("USA",129);
        hm.put("UK",111);
        System.out.println(hm); //{USA=129, UK=111, India=100}
        //tree Map
        TreeMap<String,Integer> tm = new TreeMap<>();
        tm.put("India",100);
        tm.put("USA",129);
        tm.put("UK",111);
        System.out.println(tm); //{India=100, UK=111, USA=129}
    }
}