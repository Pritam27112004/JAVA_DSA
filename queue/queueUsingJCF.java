import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayDeque;

public class queueUsingJCF {
    public static void main(String[] args) {
    //     Queue<Integer> q = new LinkedList<>(); //as queue is an interface not a class so wueue is implemented via linkedlist and ArrayDeque
    //     q.add(1);
    //     q.add(2);
    //     q.add(3);
    //     while(!q.isEmpty()){
    //         System.out.print(q.peek() + " ");
    //         q.remove(); //1 2 3
    // }

    Queue<Integer> q = new ArrayDeque<>(); 
        q.add(1);
        q.add(2);
        q.add(3);
        while(!q.isEmpty()){
            System.out.print(q.peek() + " ");
            q.remove(); //1 2 3
    }
}
}