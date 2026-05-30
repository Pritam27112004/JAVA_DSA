import java.util.*;
public class qs{
    public static void main(String args[]){
        int start[] = {1,3,0,5,8,5};
        int end[] = {2,4,6,7,9,9};
        //end time er basis e already sorted
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        //taking first activity as the first one
        maxAct = 1;
        ans.add(0);
        int lastend = end[0];
        for(int i = 1;i<start.length;i++){
            if(start[i]>=lastend){
                maxAct++;
                ans.add(i);
                lastend = end[i];
            }
        }
        System.out.println("max activities: "+maxAct); //4
    }
}