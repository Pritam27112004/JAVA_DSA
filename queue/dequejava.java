import java.util.*;
public class dequejava{
    public static void main(String args[]){
      //implementing using jcf
      Deque<Integer> deque = new LinkedList<>();
      deque.addFirst(1);
      deque.addFirst(2);
      System.out.println(deque); //[2, 1]
    }
}