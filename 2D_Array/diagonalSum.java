public class diagonalSum {
    public static int diagonalSumPrint(int matrix[][]){
         //int sum = 0;
         
        //  for(int i = 0;i<matrix.length;i++){
        //     for(int j = 0;j<matrix[0].length;j++){
        //         //for primary diagonal
        //         if(i==j){
        //             sum = sum + matrix[i][j];
        //         }
        //         //for secondary diagonal
        //         else if(i+j == matrix.length-1){
        //             sum+= matrix[i][j];

        //         }
        //     }
        //  }
        // return sum;



        //more optimised code
        int sum = 0;
        for(int i = 0;i<matrix.length;i++){
            //primary diagonal
            sum = sum + matrix[i][i];
            //secondary diagonal
            if(i != matrix.length-1-i){
            sum = sum + matrix[i][matrix.length-1-i];
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        int matrix[][] = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        System.out.print(diagonalSumPrint(matrix));
        
    }
}