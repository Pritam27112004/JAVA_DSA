// public class questions {
//     public static float Avg(int a,int b,int c){
//         return (a+b+c)/3;
//     }
//     public static void main(String[] args) {
//         int a = 12;
//         int b = 11;
//         int c = 11;
//         System.out.print("The average of the numbers " + Avg(a,b,c));
//     }
// }

// public class questions {
//     public static boolean isEven(int a){
//         if(a%2==0){
//             return true;
//         }else{
//         return false;
//         }
//     }
//     public static void main(String[] args) {
//         int a = 11;
//         System.out.print(isEven(a)); 
//     }
// }

// public class questions {
//     public static int rev(int a){
//         int n = 0;
//         while(a > 0){
//             int r = a % 10;
//             n = n * 10 + r;
//             a = a / 10;
//         }
//         return n;
//     }
//     public static void main(String[] args) {
//         int a = 122;
//         if(a == rev(a)){
//             System.out.print("The number is a palindrome");
//         }else{
//             System.out.print("The number is not a palindrome");
//         }
//     }
// }


public class questions {
    public static int sumdigit(int a){
      int n =0;
      while(a>0){
        int r = a% 10;
        n = n + r ;
        a = a/10;
      }
      return n ;
    }
    public static void main(String[] args) {
      int a = 122;
      System.out.print("the sum of all digits " +sumdigit(a));
    }
}