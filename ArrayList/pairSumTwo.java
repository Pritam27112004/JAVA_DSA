import java.util.*;
public class pairSumTwo {
    public static boolean pairSumOfSortedAndRotated(ArrayList<Integer> list, int target){
       //getting the breaking point
       int bp = -1;
       int n = list.size();

       for(int i = 0;i<list.size();i++){
        if(list.get(i)>list.get(i+1)){
            bp = i;
            break;
        }
       }
       //initializing pointers
       int lp = bp + 1; //smallest element
       int rp = bp;//largest element
       while(lp!= rp){
         //case 1
         if(list.get(lp)+list.get(rp)==target){
            return true;
         }
         //case 2
         else if(list.get(lp)+list.get(rp)<target){
            lp = (lp+1) % n;
         }
         //case 3
         else{
            rp = (rp-1+n)%n;
         }
       }

       return false;


    }
    public static void main(String[] args) {
        ArrayList <Integer> list = new ArrayList<>();
        list.add(11);list.add(15);list.add(6);list.add(8);list.add(9);list.add(10);
        int target = 16;
        System.out.println(pairSumOfSortedAndRotated(list,target));//true

    }
}