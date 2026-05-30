//finding number of time a key is present in the matrix
public class assignment {
    public static int linierSearch(int matrix[][],int key){
       int sum = 0;
       for(int i = 0; i < matrix.length; i++){
        for(int j=0;j<matrix[0].length;j++){
            if(matrix[i][j]==key){
                sum++;
            }
        }
       }
       return sum;
        
            
    }
    public static int sumRow(int matrix[][],int row){
         int r = row-1;
         int sum = 0;
         for(int j = 0;j<matrix[0].length;j++){
            sum = sum + matrix[r][j];
         }
         return sum;
    }
    //this transpose function is only valid for sqare matrix
    public static void transpose(int matrix[][]){
         for(int i =0;i<matrix.length;i++){
            for(int j =0;j<matrix[0].length;j++){
                if(i<j){ //for ensuring no double swaping
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i]= temp;
                }
            }
         }
         for(int i =0 ;i<matrix.length;i++){
            for(int j= 0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
         }
    }
    //valid for all type of matrix
    public static void transposeBetterSol(int matrix[][]){
        int m = matrix.length;
        int n = matrix[0].length;
        int transpose[][] = new int[n][m];
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                transpose[j][i] = matrix[i][j];
            }
                
        }
        for(int i =0 ;i<transpose.length;i++){
            for(int j= 0;j<transpose[0].length;j++){
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println();
         }
    }
    public static void main(String[] args) {
        // int matrix[][] = {
        //     {4,7,8},
        //     {8,8,7}
        // };
        // int key = 7;
        //System.out.print(linierSearch(matrix, key));
        // int matrix[][] = {
        //     {1,4,9},
        //     {11,4,3},
        //     {2,2,3}
        // };
        // int row = 2;
        // System.out.print(sumRow(matrix,row));
                int matrix[][] = {
            {1,4,9},
            {11,4,3},
        };
// 1 11 
// 4 4
// 9 3
        transposeBetterSol(matrix);
    }
}