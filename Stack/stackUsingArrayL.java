//creating stack using array list
import java.util.ArrayList;
public class stackUsingArrayL{
    static class Stack{
        static ArrayList<Integer> list = new ArrayList<>();
        //checking whether the stack is empty or not
        public static boolean isEmpty(){
            return list.size() == 0;
        }
        //pushing element to the stack
        public static void push(int data){
            list.add(data);
        }
        //poping the last element
        public static int pop(){
            if(isEmpty()){
                return -1; //stack is empty
            }
            int top = list.get(list.size()-1);
            list.remove(list.size()-1);
            return top;
        }
        //peak 
        public static int peek(){
            if(isEmpty()){
                return -1; //stack is empty
            }
            return list.get(list.size() - 1);
        }
    }
    public static void main(String args[]){
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while(!s.isEmpty()){ //jotokhon stack is not empty
           System.out.print(s.peek() + " "); //3 2 1
           s.pop();
        }

    }
}
