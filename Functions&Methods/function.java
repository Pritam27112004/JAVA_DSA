// public class function {
//     //writting the function which starts with public static and data type 
//     public static void printH({
//         System.out.println("Hello World");
//     })
//     public static void main(String[] args) {
//     printH(); //ccalling the function
//     }
// }


//writing the return statement
// public class function {
//     //writting the function which starts with public static and data type 
//     public static void printH(){
//         System.out.println("Hello World");
//         System.out.println("hello");
//         System.out.println("hello");
//         return ;
//     }
//     public static void main(String[] args) {
//     printH(); //calling the function
//     }
// }


// //if the data type of function is int then the return type is expected as int
// public class function {
//     //writting the function which starts with public static and data type 
//     public static int printH(){
//         System.out.println("Hello World");
//         System.out.println("hello");
//         System.out.println("hello");
//         return 3 ;
//     }
//     public static void main(String[] args) {
//     printH(); //calling the function
//     }
// }



// //taking parameter
// import java.util.*;
// public class function {
//     public static void Sum(int a , int b){ //the parameters pased here-formal parameters/parameters
//        int sum = a + b;
//        System.out.println("The sum of a and b is: " + sum);
//     }
//     public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the value of a");
//     int a = sc.nextInt();
//     System.out.println("Enter the value of b");
//     int b = sc.nextInt();
//      Sum(a,b); //the parameters passed here-arguments/actual parameters
//     }
//}



//swapping values
//taking parameter
// import java.util.*;
// public class function {
//     public static void Swap(int a , int b){ 
//        int p = a;
//        a = b;
//        b = p;
//        System.out.println("The value of a is: " + a);
//        System.out.println("The value of b is: " + b);
       
//     }
//     public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the value of a");
//     int a = sc.nextInt();
//     System.out.println("Enter the value of b");
//     int b = sc.nextInt();
//     Swap(a,b);
     
//     }
// }

// //finding out the product of two number
// import java.util.*;
// public class function{
//   public static int Product(int a,int b){
//      int product = a*b;
//      return product;
//   }
//   public static void main(String[] args) {
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the value of a");
//     int a = sc.nextInt();
//     System.out.println("Enter the value of b");
//     int b = sc.nextInt();
//     System.out.println("the product of the number is " + Product(a,b));
//   }
// }


//calculate factorial of a number
// import java.util.*;
// public class function{
//   public static int Fact(int n){
//     if(n==0){
//       return 1;
//     }else{
//       return n*Fact(n-1);
//     }
//   }
//   public static void main(String[] args){
//     Scanner sc = new Scanner(System.in);
//     System.out.println("Enter the value of n");
//     int n = sc.nextInt();
//     System.out.println("The factorial of the number n is " +Fact(n));
//   }
// }

//calculating binomial coefficient nCr = n!/r!(n-r)!
import java.util.*;
public class function {
  public static int Fact(int n ){
    if(n==0){
      return 1;
    }else{
      return n*Fact(n-1);
    }
  }
  public static double BionomialCoe(int n, int r){
    double bino = (double)Fact(n)/(Fact(r)*Fact(n-r)) ; 
    return bino;
  }
  public static void main(String[] args ){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter n");
    int n = sc.nextInt();
    System.out.println("Enter r");
    int r = sc.nextInt();
    System.out.println("The bionomial coefficient is "+BionomialCoe(n,r));
  }
}