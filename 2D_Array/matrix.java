// import java.util.*;
// public class matrix {
//     public static void main(String[] args) {
//         int matrix[][] = new int[3][3];
//         int m = matrix.length;
//         int n = matrix[0].length;
//         Scanner sc = new Scanner(System.in);
//         System.out.println("input the matrix elements");
//         //taking input for matix
//         for(int i = 0;i<m;i++){
//             for(int j =0;j<n;j++){
//                 matrix[i][j] = sc.nextInt();
//             }
//         }
//          //printing matrix
//         for( int i = 0;i<m;i++){
//             for(int j =0;j<n;j++){
//                 System.out.print(matrix[i][j] + " ");

//             }
//             System.out.println();
// // 2 2 2 
// // 4 5 6
// // 3 4 5
//         }
//     }
// }
    
//searching element inside matrix

import java.util.*;
public class matrix {
    public static boolean search(int matrix[][],int key){
       for(int i = 0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                if(matrix[i][j]==key){
                    System.out.println("element found at position ("+i+"," +j+")");
                    return true;
                }
            }
            
        }
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = new int[3][3];
        int m = matrix.length;
        int n = matrix[0].length;
        Scanner sc = new Scanner(System.in);
        System.out.println("input the matrix elements");
        //taking input for matix
        for(int i = 0;i<m;i++){
            for(int j =0;j<n;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
         //printing matrix
        for( int i = 0;i<m;i++){
            for(int j =0;j<n;j++){
                System.out.print(matrix[i][j] + " ");

            }
            System.out.println();
        }
        int key = 2;
        search(matrix,key);
    }
}