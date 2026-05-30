// import java.util.*;
// class ZeroOne{
//     public static void fracKnap(int wt[],int v[],int n,int W){
//           double arr[][] = new double[n][2];
//           for(int i = 0;i<n;i++){
            
//             arr[i][0] = (double)v[i]/wt[i];
//             arr[i][1] = i;
            
//           }
//        Arrays.sort(arr,(a,b)->Double.compare(b[0],a[0]));
//        double val = 0.0;
//        for(int i = 0;i<n;i++){
//            int ind = (int)arr[i][1];
//            if(wt[ind]<=W){
//             W = W - wt[ind];
//             val+=v[ind];
//            }else{
//             val+=W*arr[i][0];
//             break;
//            }
//        }
//        System.out.println(val);
//     }
//     public static void main(String args[]){
//         int wt[] = {5,10,20,30,40};
//         int v[] = {30,20,100,90,160};
//         int n = wt.length;
//         fracKnap(wt,v,n,60);

//     }
// }

import java.util.*;
class ZeroOne{
    public static void KS(int wt[],int v[],int n,int W){
        int dp[][]= new int[n+1][W+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<W+1;j++){
                if(i ==0 || W == 0)dp[i][j] = 0;
            }
        }
        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<W+1;j++){
                int val = v[i-1];
                int weight = wt[i-1];
                if(weight<=j){
                    dp[i][j] = Math.max(val + dp[i-1][j-weight],dp[i-1][j]);
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        System.out.println(dp[n][W]);
         
    }
    public static void main(String args[]){
        int wt[] = {5,10,20,30,40};
        int v[] = {30,20,100,90,160};
        int n = wt.length;
        
        KS(wt,v,n,60);i
    }
}