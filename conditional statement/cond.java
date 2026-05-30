// public class cond {
//     public static void main(String[] args) {
//         //conditional statement >> if else statement
//         int age = 22;
//         if(age>=18){
//             System.out.println("You are eligible to vote.");
//         }else{
//             System.out.println("You are not eligible to vote.");
//         }
//     }
// }


// public class cond {
//     public static void main(String[] args) {
//         //conditional statement >> if else statement
//         int age = 18;
//         if(age>=18){
//             System.out.println("You are eligible to vote.");
//         }
//         if(age>=13 && age<=18){
//             System.out.println("teenager");
//         }else{
//             System.out.println("You are not eligible to vote.");
//         }
//     }
// }
//using if in both the time , the compiler will check both the statement
//You are eligible to vote.
//teenager


// public class cond {
//     public static void main(String[] args) {
//         //conditional statement >> if else statement
//         int age = 18;
//         if(age>=18){
//             System.out.println("You are eligible to vote.");
//         }
//         else if(age>=13 && age<=18){
//             System.out.println("teenager");
//         }else{
//             System.out.println("You are not eligible to vote.");
//         }
//     }
// }
//You are eligible to vote.
//now the compiler will check only the first one 
//if first one is true then if will not check else if

// public class cond {
//     public static void main(String[] args) {
//         int num = 10;
//         int r = num % 2;
//         switch(r){
//             case 0:
//                 System.out.println("Even number");
//                 break;
//             default:
//                 System.out.println("Odd number");
//                 break;
            
//         }
//     }
// }
//Even number

import java.util.*;

public class cond {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         int a = sc.nextInt();
            int b = sc.nextInt();
            char op = sc.next().charAt(0);
            switch(op){
                case '+':
                    System.out.println(a + b);
                    break;
                case '-':
                    System.out.println(a - b);
                    break;
                case '*':
                    System.out.println(a * b);
                    break;
                case '/':
                    if (b != 0) {
                        System.out.println(a / b);
                    } else {
                        System.out.println("Division by zero is not allowed.");
                    }
                    break;
                default:
                    System.out.println("Invalid operator");
            }
    }
}