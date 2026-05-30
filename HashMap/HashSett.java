import java.util.*;
public class HashSett {
    public static void main(String[] args) {
        //operations
        // HashSet<Integer> set = new HashSet<>();
        // set.add(1);
        // set.add(2);
        // set.add(4);
        // set.add(2);
        // System.out.print(set); //[1, 2, 4]
        // System.out.println(set.contains(2));//true
        // System.out.println(set.contains(9));//false
        // set.remove(2);
        // System.out.println(set.contains(2));//false
        // System.out.println(set.size());
        // set.clear();
        // System.out.print(set.isEmpty());//true
        //iteration on hashSet
        HashSet<String> cities = new HashSet<>();
        cities.add("Paris");
        cities.add("Tokyo");
        cities.add("New York");
        cities.add("Paris");
        //a. using iterator
        Iterator i = cities.iterator();
        while(i.hasNext()){
            System.out.println(i.next());
//             New York
//             Tokyo
//             Paris
        }   
        //b. using formal process
        for(String city : cities){
            System.out.println(city);
        }
        //linked hashset
        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        lhs.add("Paris");
        lhs.add("Tokyo");
        lhs.add("NewYork");
        lhs.add("Paris");
        System.out.println(lhs); //[Paris, Tokyo, New York] ->> order of insertion

    }
}