//java exception handeling 
//exception handeling : used to tackle exception/error in runtime
//the problem : the below program will throw an exception : zero division 
//but the below program dond have exception handeling 
// class Exp1{
//     public static void main(String args[]){
//         int n = 1;
//         int m = 0;
//         System.out.println(n/m);
//     }
// }
// Exception in thread "main" java.lang.ArithmeticException: / by zero
//         at Exp1.main(Exp1.java:9)


//try - catch
import java.util.*;
class Exp1{
    public static void main(String args[]){
        int n = 1;
        int m = 0;
        try{
              System.out.println(n/m);
              System.out.println("try bock"); //this line is not executed
        }catch(ArithmeticException e){
            System.out.println("zero division error => "+e.getMessage()); //zero division error
        }
    }
}
