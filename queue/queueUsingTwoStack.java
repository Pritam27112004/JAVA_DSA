import java.util.*;
public class queueUsingTwoStack {
    static class Queue{
        static Stack<Integer> s1 = new Stack<>();
        static Stack<Integer> s2 = new Stack<>();

        public static boolean isEmpty(){
            return s1.isEmpty();
        }
        //add
        public static void add(int data){
            //step1 --- s1 theke s2 te element push kora jotokhon na s1 empty ho66e
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            //step 2 --- s1 e data push new data koro
            s1.push(data);
            //step 3 -- again s2 theke element tule s1 e add kora
            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
        }
        //remove
        public static int remove(){
            if(s1.isEmpty()){
                return -1;
            }
            return s1.pop();
        }
        //peek
        public static int peek(){
            if(s1.isEmpty()){
                return -1;
            }
            return s1.peek();
        }
    }
    public static void main(String[] args) {
        Queue q = new Queue();
        q.add(1);
        q.add(2);
        q.add(3);
        while(!q.isEmpty()){
            System.out.print(q.remove()+" ");  //1 2 3 
        }

    }
}