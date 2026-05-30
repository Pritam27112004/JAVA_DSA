// [3]Write a program to convert a given array into a collection with the asList()
// method.
import java.util.*;
class Qs3{
    public static void main(String args[]) {

        String arr[] = {"Apple","Banana","Mango","Orange"};

        List<String> list = Arrays.asList(arr);

        System.out.println("Collection Elements:");
        for(String s : list){
            System.out.println(s);
        }
    }
}