//while loop
// public class loop {
//     public static void main(String[] args) {
//         int i = 1;
//         while(i<10){
//             System.out.println("Hello World " + i);
//             i++;
//         }
//     }
// }


//sum of n natural number
// import java.util.Scanner; 
// public class loop {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n = sc.nextInt();
//         int i = 0;
//         int sum = 0;
//         while(i<=n){
//             sum += i; 
//             i++;
//         }
//         System.out.println("Sum of first " + n + " natural number is: " + sum);

//         }
//     }

//for loop
// public class loop {
//     public static void main(String[] args) {
//         for(int i =0;i<10;i++){
//             System.out.println("Hello World " + i);
//         }
//     }
// }

//printing sqare pattern
// public class loop {
//     public static void main(String[] args) {
//         for(int i =1;i<=4;i++){
//             for(int j=1;j<=4;j++){
//                 System.out.print("*");
//             }
//             System.out.println("\n"); // 
//         }
//     }
// }
// ****

// ****

// ****

// ****

//printing reverse of a number
// import java.util.Scanner;
// public class loop {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter a number: ");
//         int n = sc.nextInt();
//         int r = 0;
//         int rn = 0;
//         while(n>0){
//             r = n%10;
//             rn = rn*10+r;
//             n = n/10;
//         }
//         System.out.println("Reverse of the number is: " + rn);
//     }
// }

//do while loop
// public class loop {
//     public static void main(String[] args) {
//         int i = 1;
//         do{
//             System.out.println("Hello World " + i);
//             i++;
//         }while(i<=10);
//     }
// }

//break statement
// public class loop {
//     public static void main(String[] args) {
//        for(int i =1;i<10;i++){
//         if(i==5){
//             break;
//         }
//         System.out.println(i);
//        }
//     }
// }

//question if user enters 10 multiple value then it will break the loop
// import java.util.Scanner;
// public class loop {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         do{
//             int n = sc.nextInt();
//             if(n%10==0){
//                 break;
//             }
//             System.out.println("You entered: " + n);
//         }while(true);
//     }
// }

//continue statement
// public class loop {
//     public static void main(String[] args) {
//         for(int i =0;i<=10;i++){
//             if(i==5){
//                 continue;
//             }
//             System.out.println(i);
//         }
//     }
// }

//question if user enters 10 multiple value then it will continue the loop
// import java.util.Scanner;
// public class loop {
//     public static void main(String[] args) {
//        do{
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         if(n%10==0){
//             continue;
//         }
//         System.out.println("You entered: " + n);
//        }while(true);
//     }
// }


//checking prime number

import java.util.Scanner;
public class loop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n = sc.nextInt();
        int p = 0;
        for(int i = 2;i<n;i++){
            if(n%i==0){
                p++;
            }
        }
        if(p==0){
            System.out.println(n + " is a prime number.");
        
        }else{
            System.out.println(n + " is not a prime number.");
        }
}
}