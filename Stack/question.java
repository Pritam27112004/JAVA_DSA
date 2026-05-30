import java.util.*;
public class question{
    //pushing element at bottom of stack
    public static void pushAtBottom(Stack<Integer> s,int data){
         if(s.isEmpty()){
            s.push(data);
            return;
         }
         int top = s.pop();
         pushAtBottom(s,data);
         s.push(top);
    }
    //reversing a string using stack
    public static String reverseString(String str){
        Stack<Character> s = new Stack<>();
       int idx = 0;
       while(idx<str.length()){
        s.push(str.charAt(idx));
        idx++;
       }
     StringBuilder revStr = new StringBuilder("");
     while(!s.isEmpty()){
        char curr = s.pop();
        revStr.append(curr);
     }
     return revStr.toString();
    }
    //reversing a stack
    public static void reverseStack(Stack<Integer> s){
        if(s.isEmpty()){
            return;
        }
        int top = s.pop();
        reverseStack(s);
        pushAtBottom(s,top);
    }
    //printing stack
    public static void printStack(Stack<Integer> s){
        while(!s.isEmpty()){
            System.out.print(s.pop()+" ");
        }
    }
    //stock span problem
     public static void stockSpan(int stocks[],int span[]){
        Stack<Integer> s = new Stack<>();
        span[0] = 1;
        s.push(0);
        for(int i = 1;i<stocks.length;i++){
            int curPrice = stocks[i];
            while(!s.isEmpty() && curPrice>stocks[s.peek()]){
                s.pop();
            }
            if(s.isEmpty()){
                span[i] = i+1;

            }else{
                int prvHigh = s.peek();
                span[i] = i-prvHigh;
            }
            s.push(i);
        }
     }
     //next greater element
     

    public static void main(String args[]){
        //adding at bottom
        // Stack<Integer> s = new Stack();
        // s.push(1);
        // s.push(2);
        // s.push(3);

        // pushAtBottom(s,4);
        // while(!s.isEmpty()){
        //     System.out.print(s.pop() + " "); //3 2 1 4 
        // }

        //reverse string
        //System.out.print(reverseString("abc")); //cba

        //reversing a stack
        // Stack<Integer> s = new Stack();
        // s.push(1);
        // s.push(2);
        // s.push(3);
        // //stack 3 2 1
        // reverseStack(s);
        // printStack(s); //1 2 3


        //stock spam problem
        // int stocks[] = {100,80,60,70,60,85,100};
        // int span[] = new int[stocks.length];
        // stockSpan(stocks,span);
        // for(int i = 0;i<span.length;i++){
        //     System.out.print(span[i] + " "); //1 1 1 2 1 5 6 
        // }
        



        //next greater element
        //-----next greater left , next smaller left , next smaller right
        int arr[] = {6,8,0,1,3};
        Stack<Integer> s = new Stack<>();
        int nextGreater[] = new int[arr.length];
        
        for(int i = arr.length-1;i>=0;i--){
            //while
            while(!s.isEmpty() && arr[s.peek()]<=arr[i]){ //we wil be pushing the index of the element
               s.pop();
            }
            //if else
            if(s.isEmpty()){
                nextGreater[i] = -1;
            }else{
                nextGreater[i] = arr[s.peek()];
            }

            //push in s
            s.push(i);
        }
        for(int i = 0;i<nextGreater.length;i++){
            System.out.print(nextGreater[i] + " ");//8 -1 1 3 -1 
        }
    }
}