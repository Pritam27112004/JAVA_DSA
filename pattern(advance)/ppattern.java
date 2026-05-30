public class ppattern {
    // public static void hollow_rectangle(int row,int col){
    //     for(int i = 1;i<=row;i++){
    //         for(int j = 1;j<=col;j++){
    //             if(i==1||i==row||j==1||j==col){
    //                 System.out.print("*");
    //         }else{
    //                 System.out.print(" ");
    //             }
    //         }
    //         System.out.println();
    //     }
    // }
    // public static void inverted_halfPyramid(int row, int col){
    //     for(int i =1;i<=row;i++){
    //         for(int j = row;j>i;j--){
    //             System.out.print(" ");
    //         }
    //         for(int k = 1; k<= i;k++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }

    // }
    // public static void half_pyramidNumbers(int row, int col){
    //     for(int  i= 0;i<row;i++){
    //         for(int j = 1 ; j<= row-i;j++ ){
    //             System.out.print(j);
    //         }
    //         System.out.println();
    //     }
    // }
    // public static void floyds_triangle(int row, int col){
    //     int p =1;
    //     for(int i = 1;i<=row;i++){
    //         for(int j = 1;j<=i;j++){
    //            System.out.print(p + " ");
    //            p++;
    //         }
    //         System.out.println();
    //     }
    // }
    // public static void zero_one(int row, int col){
    //     for(int i = 1; i<= row;i++){
    //        for(int j = 1; j<= i;j++){
    //         if((i+j)%2==0){
    //             System.out.print("1");
    //         }else{
    //             System.out.print("0");
    //         }
    //        }
    //        System.out.println();
    //     }
    // }
    // public static void butterfly(int n){
    //     //upper half
    //     for(int i =1;i<=n;i++){
    //         for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         for(int k = 1;k<=2*(n-i);k++){
    //             System.out.print(" ");
    //         }
    //          for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    //     //lower half
    //     for(int i =n;i>=1;i--){
    //         for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         for(int k = 1;k<=2*(n-i);k++){
    //             System.out.print(" ");
    //         }
    //          for(int j =1;j<=i;j++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }

    // }
    // public static void solidRombus(int n){
    //     for(int i =1;i<=n;i++){
    //         for(int j = n;j>i;j--){
    //             System.out.print(" ");
    //         }
    //         for(int k =1;k<=n;k++){
    //             System.out.print("*");
    //         }
    //         System.out.println();
    //     }
    // }
    //hollow rombus
// public static void holloRombus(int n){
//         for(int i =1;i<=n;i++){
//              for(int j = n;j>i;j--){
//                  System.out.print(" ");
//              }
//              for(int j = 1; j<=n;j++){
//                 if(i==1||i==n||j==1||j==n){
//                     System.out.print("*");
//                 }else{
//                     System.out.print(" ");
//                 }
//              }
//              System.out.println();
//         }
//     }
public static void diamond(int n){
    // first half
    for(int i = 1; i <= n; i++){
        for(int j = 1; j <= (n - i); j++){
            System.out.print(" ");
        }
        for(int k = 1; k <= (2 * i) - 1; k++){
            System.out.print("*");
        }
        System.out.println();
    }
    // lower half
    for(int i = n - 1; i >= 1; i--){
        for(int j = 1; j <= (n - i); j++){
            System.out.print(" ");
        }
        for(int k = 1; k <= (2 * i) - 1; k++){
            System.out.print("*");
        }
        System.out.println();
    }
}

public static void main(String[] args) {
        // hollow_rectangle(4,5);
// *****
// *   *
// *   *
// *****
    //    inverted_halfPyramid(4,4);
//    *
//   **
//  ***
// ****
    //   half_pyramidNumbers(5,5);
// 12345
// 1234
// 123
// 12
// 1 
    //  floyds_triangle(5,5);
// 1 
// 2 3
// 4 5 6
// 7 8 9 10
// 11 12 13 14 15
        // zero_one(5,5);
// 1
// 01
// 101
// 0101
// 10101
// butterfly(5);
// *        *
// **      **
// ***    ***
// ****  ****
// **********
// **********
// ****  ****
// ***    ***
// **      **
// *        *

//     //  solidRombus(5);
//     *****
//    *****
//   *****
//  *****
// *****
// holloRombus(5);
//     *****
//    *   *
//   *   *
//  *   *
// *****
diamond(4);
//    *
//   ***
//  *****
// *******
//  *****
//   ***
//    *
    }
}