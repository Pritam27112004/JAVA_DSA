//connect n ropes
import java.util.*;
public class qs2{
    public static void main(String args[]){
        int ropes[] = {2,3,3,4,6};
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for(int x : ropes){
            pq.add(x);
        }
        int cost = 0;
        while(pq.size() > 1){
           int rope = pq.remove()+pq.remove();
           pq.add(rope);
           cost += rope;
        }
        System.out.println(cost);//41
    }
}