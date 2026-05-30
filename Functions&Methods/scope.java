//method scope
public class scope {
    public static int Sum(){
        System.out.print(s);//we cant use the variable befoore declaring line
        int s = 123; //here we have declaerd the variable
        //now we can use the variable s after declaring

    }
    public static void prinS(){
        System.out.print(s) //we cant print s as wwe can
        //use variable inside the function in which we have
        //declared the variable .
    }
    public static void main(String[] args) {
       
    //block scope
       {
             int p = 222;
             System.out.print(p)
       }
       System.out.print(p); //we cant use the variable p here as it is
       //declared inside the block and we can use it only inside the block
    }
}