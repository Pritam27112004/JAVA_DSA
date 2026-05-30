import java.util.*;
public class questions{
    //first non repeating letter in a stream
    public static void firstNonRepeating(String str){
        int freq[] = new int[26];
        Queue<Character> q = new LinkedList<>();
        for(int i = 0;i<str.length();i++){
            Character ch = str.charAt(i);
            q.add(ch);
            freq[ch-'a']++;
            while(!q.isEmpty() && freq[q.peek()-'a']>1){
                q.remove();
            }
            if(q.isEmpty()){
                System.out.print(-1);
            }else{
                System.out.print(q.peek());
            }
            System.out.println();
        }
    }
    //interleave 2 halfes of a queue
    public static void interleave(Queue<Integer> q){
        Queue<Integer> firsthalf = new LinkedList<>();
        int n = q.size()/2;
        for(int i = 1;i<=n;i++){
            firsthalf.add(q.remove());
        }
        while(!firsthalf.isEmpty()){
            q.add(firsthalf.remove());
            q.add(q.remove());
        }
        while(!q.isEmpty()){
            System.out.print(q.remove());
        }

    }

    public static void main(String args[]){
       //first non repeating letter in a stream
       String str = "aabccxb";
       firstNonRepeating(str); //a-1bbbbx
       //interleave 2 halfes of a queue
       Queue<Integer> q = new LinkedList<>();
       q.add(1);
       q.add(2);
       q.add(3);
       q.add(4);
       q.add(5);
       q.add(6);
       q.add(7);
       q.add(8);
       q.add(9);
       q.add(10);
       interleave(q); //16273849510


    }
}