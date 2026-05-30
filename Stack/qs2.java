import java.util.*;
public class qs2{
    //valid parenthesis
    public static boolean validParenthesis(String str){
        Stack<Character> s = new Stack<>();
        for(int i = 0;i<str.length();i++){
            //if opening bracket,push in stack
            if(str.charAt(i)=='(' || str.charAt(i) == '{' || str.charAt(i)=='['){
                s.push(str.charAt(i));
            }
            //if closing bracket then pop
            else{
                if(s.isEmpty()){ //  ")))))" -->> false (the stack is already empty)
                    return false;
                }else if((str.charAt(i)==')' && s.peek()=='(' )|| (str.charAt(i) =='}' && s.peek()=='{' )|| (str.charAt(i)==']' && s.peek()=='[')){
                    s.pop();
               }else{
                return false;
            }
          }
        }
        return s.isEmpty();
    }
    //duplicate parenthesis
    public static boolean duplicateParenthesis(String str){
       Stack<Character> s = new Stack<>();
       for(int i = 0;i<str.length();i++){
         Character ch = str.charAt(i);
        //opening bracket/operand/operator
        if(ch == '(' || ch == '+' || ch == '-' || ch == '*' || ch == '/' || (ch>='a' && ch<='z')){
            s.push(ch);
        }else{
            //closing bracket
            int count = 0;
            while(s.peek()!= '('){
                s.pop();
                count++;
            }
            if(count == 0) return true;
            s.pop();  //pop opening bracket

        }
       }
       return false;
    }
    //maximum area of a histogram
    public static int maxAreaHistogram(int arr[]){
        int maxArea = 0;
        int nsr[] = new int[arr.length]; 
        int nsl[] = new int[arr.length];
       //next smaller right 
       Stack<Integer> s = new Stack<>();
       for(int i = arr.length-1;i>=0;i--){
        while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
            s.pop();
        }
        if(s.isEmpty()){
            nsr[i] = arr.length;
        }else{
            nsr[i] = s.peek();
        }
        s.push(i);
       }
       //next smaller left
         s = new Stack<>();
         for(int i = 0;i<arr.length;i++){
            while(!s.isEmpty() && arr[s.peek()]>=arr[i]){
                s.pop();
            }
            if(s.isEmpty()){
                nsl[i] = -1;
            }else{
                nsl[i] = s.peek();
            }
            s.push(i);
         }
       //current area
       for(int i = 0;i<arr.length;i++){
        int width = nsr[i]-nsl[i]-1;
        int currArea = arr[i]*width;
        maxArea = Math.max(maxArea,currArea);
       }
       return maxArea;
    }
    public static void main(String args[]){
       String str = "({})[]]";
       System.out.println(validParenthesis(str));//false
       String ss1 = "((a+b))";
         System.out.println(duplicateParenthesis(ss1));//true
            String ss2 = "((a+b)+(c+d))";
            System.out.println(duplicateParenthesis(ss2));//false
        int arr[] = {2,1,5,6,2,3};
        System.out.println(maxAreaHistogram(arr));//10


       
    }
}