// public class tilingProblem {
//     public static int ways(int n){//2xn floor size
//        //base case
//        if(n==0 || n ==1){
//         return 1;
//        }
//        //when tile is placed vertically
//        int verticalCoice = ways(n-1);
//        //when tile is placed horizontally
//        int horizontalChoice = ways(n-2);
//        int totalChoice = verticalCoice + horizontalChoice;
//        return totalChoice;
//     }
//     public static void main(String[] args) {
//         int n =15;
//         System.out.println(ways(n));//987
//     }
// }


public class tilingProblem {
    public static int ways(int n){//2xn floor size
       if(n==0 || n ==1){
        return 1;
        }
       return ways(n-1) + ways(n-2);
    }
    public static void main(String[] args){
        int n =15;
        System.out.println(ways(n));//987
    }
} 