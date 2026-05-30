// public class funcOverloading {
//     public static int Sum(int a, int b){
//         return a+b;
//     }
//     public static int Sum(int a ,int b, int c){
//         return a+b+c;    }
//     public static float Sum(float a,float b){
//         return a+b;
//     }
//     public static void main(String[] args) {
//        System.out.println("The output for 2sum" + Sum(2,2));
//        System.out.println("THe output for 3sum "+Sum(2,2,2));
//        System.out.println("The output for floot sum "+Sum(2.2f,2.3f));
//     }
// }

// The output for 2sum4
// THe output for 3sum 6
// The output for floot sum 4.5

//checking prime number
// public class funcOverloading{
//     public static boolean isPrime(int n ){
//         if(n==2){
//             return true;
//         }
//         for(int i=2;i<=n-1;i++){
//             if(n%i==0){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String[] args){
//         int n = 10;
//         if(isPrime(n)){
//             System.out.println("Prime number");
//         }else{
//             System.out.println("Not a prime number");
//         }
//     }
// }

//optimised way
// public class funcOverloading{
//     public static boolean isPrime(int n){
//         if(n==2){
//             return true;
//         }
//         for(int i = 2;i<=Math.sqrt(n);i++){
//             if(n%i==0){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String[] args){
//         int n  = 2;
//         if(isPrime(n)){
//             System.out.println("Prime number");
//         }else{
//             System.out.println("Not a prime number");
//         }
//     }
// }
    

//prime in a range
public class funcOverloading{
    public static boolean isPrime(int n){
        if(n==2){
            return true;
        }
        for(int i = 2;i<=Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    public static void primeRange(int n){
        for(int j = 2;j<=n;j++){
            if(isPrime(j)){
               System.out.print(j + " ");
            }
        }
         
    }
    public static void main(String[] args){
        int n  = 20;
        primeRange(n);
    }
}