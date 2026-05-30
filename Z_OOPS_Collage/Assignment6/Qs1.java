//Write a program to work with multiple catch block.
//Write a program to work with different built in exceptions.
import java.util.*;
class Qs1{
    public static void main(String args[]){
        int a = 10;
        int b = 0;
        int z = 0;
        int arr[] = new int[3];
        try{
        try{
            z = a/b;
         }catch(ArithmeticException e){
              System.out.println("zero division error");
         }
         int p = arr[4];
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("array index out of bound");
         }
    }
}
// zero division error
// array index out of bound