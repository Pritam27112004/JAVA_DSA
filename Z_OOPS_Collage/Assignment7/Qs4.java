// [4]Write a program in java to display the contents of a HashTable using
// enumeration.
import java.util.*;
class Qs4{
     public static void main(String args[]) {

        Hashtable<Integer,String> ht = new Hashtable<>();

        ht.put(1,"Java");
        ht.put(2,"Python");
        ht.put(3,"C");

        Enumeration<Integer> keys = ht.keys();

        while(keys.hasMoreElements()){
            Integer key = keys.nextElement();
            System.out.println(key + " : " + ht.get(key));
        }
    }
}