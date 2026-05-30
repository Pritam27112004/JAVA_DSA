//[2]Develop a code to create a vector object and convert it to array.
import java.util.*;
class Qs2{
    public static void main(String args[]){
        Vector<String> v = new Vector<>();
        v.add("Java");
        v.add("Python");
        v.add("C++");

        String arr[] = new String[v.size()];

        v.toArray(arr);

        System.out.println("Array Elements:");

        for(String s : arr){
            System.out.println(s);
        }
    }
}