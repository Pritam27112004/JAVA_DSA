public class searching {
    public static boolean staircaseSearch(int matrix[][],int key){
           //starting from right top
           int row = 0;
           int col = matrix[0].length - 1;
           while(row < matrix.length && col >= 0){
            if(matrix[row][col] == key){
                System.out.print("found at "+row +","+ col);
                return true;
            }
            else if(key < matrix[row][col]){
                col--;
            }
            else{
                row++;
            }
           }
           System.out.print("key not found");
           return false;

    }
    public static boolean leftBottomStairCaseSearch(int matrix[][],int key){
        //left bottom 
        int row = matrix.length - 1;
        int col = 0;
        while(row>=0 && col <matrix.length){
            if(matrix[row][col]==key){
                System.out.print("found at "+row +","+ col);
                return true;
            }
            else if(matrix[row][col]>key){
                row--;
            }
            else{
                col++;
            }
        }
        System.out.print("not found");
        return false;
    }
    public static void main(String[] args) {
        int matrix[][] = {
            {10,20,30,40},
            {15,25,35,45},
            {27,29,37,48},
            {32,33,39,50}
        };
        int key = 100;
        // staircaseSearch(matrix,key); //found at 3,1
        // leftBottomStairCaseSearch(matrix,key); found at 3,1
         staircaseSearch(matrix,key);//key not found
    }
}