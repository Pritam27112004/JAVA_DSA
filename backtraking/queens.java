// public class queens {
//     //n queens problem -- only placing iin n rows 
//     public static void nQueens(char board[][],int row){
//        //base case 
//        if(row == board.length){
//         printBoard(board);
//         return ;
//        }

//        //column loop
//        for(int j =0 ;j<board.length;j++){
//           board[row][j] = 'Q'; //occupying the row
//           nQueens(board,row+1); //calling the function for next row
//           board[row][j] = '.'; //backtracking
// // Q . 
// // Q .

// // Q .
// // . Q

// // . Q
// // Q .

// // . Q
// // . Q

//        }
//     }
//     public static void printBoard(char board[][]){
//         for(int i = 0;i<board.length;i++){
//             for(int j =0;j<board.length;j++){
//                 System.out.print(board[i][j]+" ");
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         int n = 2;
//         char board[][] = new char[n][n];
//         //inetialize
//         for(int i = 0;i<n;i++){
//             for(int j =0 ;j<n;j++){
//             board[i][j] = '.';
//             }
//         }
//      nQueens(board,0);
//     }
// }


//checking the safe place 
public class queens {
    public static boolean isSafe(char board[][],int row, int col){
        //vertically up
        for(int i = row-1;i>=0;i--){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        //diagonal left up
        for(int i = row-1,j=col-1;i>=0 && j>=0;i--,j--){
            if(board[i][j]=='Q'){
                return false;
            }
        }

        //diagonal right up
        for(int i = row-1,  j=col+1 ; i>=0 && j<board.length; i-- , j++ ){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }

    public static void nQueens(char board[][],int row){
       //base case 
       if(row == board.length){ 
        count++;
        printBoard(board);
        return ;
       }

       //column loop
       
         for(int j =0 ;j<board.length;j++){
            if(isSafe(board,row,j)){
            board[row][j] = 'Q'; //occupying the row
            nQueens(board,row+1); //calling the function for next row
            board[row][j] = '.'; //backtracking
            }
}

// . Q . . 
// . . . Q 
// Q . . . 
// . . Q . 

// . . Q . 
// Q . . . 
// . . . Q 
// . Q . .

}
    public static void printBoard(char board[][]){
        for(int i = 0;i<board.length;i++){
            for(int j =0;j<board.length;j++){
                System.out.print(board[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
    }
     
    //to count total number of ways , lets initiate a static variable
    public static int count = 0;

    public static void main(String[] args) {
        int n = 4;
        char board[][] = new char[n][n];
        //inetialize
        for(int i = 0;i<n;i++){
            for(int j =0 ;j<n;j++){
            board[i][j] = '.';
            }
        }
     nQueens(board,0);
     System.out.println("Total number of ways = "+count);
    }
}