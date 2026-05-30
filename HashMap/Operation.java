import java.util.HashMap;
public class Operation{
    public static void main(String args[]){
      HashMap<String,Integer> hm = new HashMap<>();
      //adding data / key value pair to the hash map
      hm.put("India",120);
      hm.put("USA",100);
      hm.put("UK",90);
      //printing the hash map
      System.out.println(hm); //{USA=100, UK=90, India=120} --->> hash map is unordered map in java, so order is not important
      //-->> adding a key which already exist in hashmap
      System.out.println(hm.put("India",22)); //returning 120 as India exist so new value is replacing the old value and returning the old value
      System.out.println(hm.put("india",333)); //hashmap is case sensitinve so it will add india
    System.out.println(hm); //{USA=100, UK=90, india=333, India=22}
    //GET operation
    System.out.println(hm.get("UK"));//90
    System.out.print(hm.get("Kolkata"));//null -->> key dosent exist in the hashmap
    
    //contains
    System.out.println(hm.containsKey("India"));//true
    System.out.println(hm.containsKey("russia"));//false
    //remove
    System.out.println(hm.remove("UK"));//90
    hm.remove("india");
    System.out.println(hm);//{USA=100,India=22}
    //size
    System.out.println(hm.size());//2
    //clear
    hm.clear();
    System.out.println(hm);//{}
    }
}