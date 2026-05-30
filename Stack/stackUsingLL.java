import java.util.*;
public class stackUsingLL {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }

    }
    static class Stack{
        static Node head = null;
        

        //checking whether the stack is empty or not
        public static boolean isEmpty(){
            return head==null;
        }
        public static void push(int data){
            Node newNode = new Node(data); //creating new node
            //if linkedlist is empty
            if(isEmpty()){
                head  = newNode;
                return;
            }
            //otherwise
            newNode.next = head;
            head = newNode;
            return;
        }
        //pop 
        public static int pop(){
            //checking if the ll is empty or not
            if(isEmpty()){
                return -1;
            }
            //otherwise just make the next of head as head and return the head and pop ot
            int top = head.data;
            head = head.next;
            return top;
        }
        //peek
        public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return head.data;
        }

    }
    public static void main(String[] args) {
        Stack s = new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        while(!s.isEmpty()){
            System.out.print(s.peek()+" ");//3 2 1
            s.pop();
        }


    }
}