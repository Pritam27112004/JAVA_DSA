public class gridWays {
    public static int countWays(int i,int j,int n,int m){//here i,j is current posotion, n is row number and m is column number
    //base case
    if(i == n-1 && j == m-1){
        return 1;
    }else if(i == n || j == m){ // boundary cross condition
        return 0;
    }
         int w1 = countWays(i+1,j,n,m);//down move
         int w2 = countWays(i,j+1,n,m);//right move
         return w1 + w2 ;
    }
    public static void main(String[] args) {
        int n = 3,m = 3;
        System.out.println(countWays(0,0,n,m)); //6
    }
}