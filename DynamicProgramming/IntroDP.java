import java.util.*;
//calculating fibonacci series using normal recursion

// public class IntroDP{
//     public static int fibonacci(int n){
//         if(n == 0 || n == 1) return n;
//         return fibonacci(n-1)+fibonacci(n-2);
//     }
//     public static void main(String args[]){
//         int n = 5;
//         System.out.print("The fibonacci number at 5 is "+fibonacci(n));
//     }
// }
//using array to store recursion call values
public class IntroDP{
    public static int fibonacci(int n,int[] f){
        if(n == 0 || n == 1) return n;
        //checking if we already got the value of f[n] or not
        if(f[n] != 0) return f[n];
        //calculate f[n] value
        f[n] = fibonacci(n-1,f)+fibonacci(n-2,f);
        return f[n];
    }
    public static int fibonacciTabulation(int n){
        int DP[] = new int[n+1];
        DP[0] = 0;
        DP[1] = 1;
        for(int i = 2;i<=n;i++){
            DP[i] = DP[i-1]+DP[i-2];
        }
        int ans = DP[n];
        return ans;
    }
    //climbing stairs problem -- recursion
    public static int countWays(int n){
        if(n == 0) return 1;
        if(n < 0) return 0;
        return countWays(n-1)+countWays(n-2);
    }
    //climbing stairs problem -- tabulation
    public static int countWaysTab(int n){
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        for(int i = 2;i<=n;i++){
            dp[i] = dp[i-1]+dp[i-2];
        }
        int ans = dp[n];
         return ans;
    }


    //climbing stairs -- variation problem(the person can take 1,2,3 stairs at once)
    public static int countWaysVariation(int n,int ff[]){
        if(n == 0) return 1;
        if(n<0) return  0;
        if(ff[n] != 0) return ff[n];
        ff[n] = countWaysVariation(n-1,ff)+countWaysVariation(n-2,ff)+countWaysVariation(n-3,ff);
        return ff[n];
    }
    //knapstack - recursion
    public static int knapstack(int val[],int wt[],int W,int n){
        if(W == 0 || n == 0) return 0;
        //valid
        if(wt[n-1]<=W){
            //include
            int ans1 = val[n-1] + knapstack(val,wt,W-wt[n-1],n-1);
            //exclude
            int ans2 = knapstack(val,wt,W,n-1);

            return Math.max(ans1,ans2);
        }else{ //invalid
          return knapstack(val,wt,W,n-1);
        }
    }
    //knapstack -- memoization
    public static int knapstackMemo(int val[],int wt[],int W,int n,int dp[][]){
    if(W == 0 || n == 0) return 0;
    if(dp[n][W]!= -1) return dp[n][W];
        //valid
        if(wt[n-1]<=W){
            //include
            int ans1 = val[n-1] + knapstackMemo(val,wt,W-wt[n-1],n-1,dp);
            //exclude
            int ans2 = knapstackMemo(val,wt,W,n-1,dp);

            dp[n][W] = Math.max(ans1,ans2);
            return dp[n][W];
        }else{ //invalid
          dp[n][W] =  knapstackMemo(val,wt,W,n-1,dp);
          return dp[n][W];
        }
    }
    //knapstack -- tabulation
    public static int knapstackTabulation(int val[],int wt[],int W){
        int n = val.length;
        //creating 2d array
        int[][] dp = new int[n+1][W+1];
        //initialising 2d array
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<W+1;j++){
                if(i == 0 || j == 0) dp[i][j] = 0;
            }
        }
        //filling of array
        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<W+1;j++){
                //valid
                int weight = wt[i-1]; //weight of i th element
                int value = val[i-1]; //value of j th element
                if(weight<=j){
                    int includeProfit = value + dp[i-1][j-weight]; //including profit of current element and looking for i - 1 elements
                    int excludeProfit = dp[i-1][j]; //excluding profit of current element and looking for other i-1 elements
                    dp[i][j] = Math.max(includeProfit,excludeProfit);
                }else{ //invalid
                   int excludeProfit = dp[i-1][j];
                   dp[i][j] = dp[i-1][j];
                }
            }
        }
        //printing dp array
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<W+1;j++){
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
// 0 0 0   0  0 0  0  0 
// 0 0 15 15 15 15 15 15 
// 0 0 15 15 15 15 15 29 
// 0 10 15 25 25 25 25 29 
// 0 10 15 45 55 60 70 70 
// 0 10 15 45 55 60 70 75
        return dp[n][W]; //75
    }

    //target sum -- tabulation -- 0/1 knapstack variation
    public static boolean targetSum(int[] nums,int Sum){
        //initialisation
       int n = nums.length;
       int s = Sum;
       boolean[][] dp = new boolean[n+1][s+1];
       //filling
       for(int i = 0;i<n+1;i++){
        for(int j = 0;j<s+1;j++){
            if(j == 0) dp[i][j] = true;
        }
       }
        for(int i = 1;i<n+1;i++){
        for(int j = 1;j<s+1;j++){
            //valid
            int v = nums[i-1];
            if(v<=j && dp[i-1][j-v]){
                //include 
                dp[i][j] = true;
            }
            //exclude
            else if(dp[i-1][j]) dp[i][j] = true;
        }
       }
       for(int i = 0;i<n+1;i++){
        for(int j = 0;j<s+1;j++){
            System.out.print(dp[i][j]+" ");
        }
        System.out.println();
       }
       return dp[n][s];
// true false false false false false false false false false false
// true false false false true false false false false false false
// true false true false true false true false false false false
// true false true false true false true true false true false
// true true true true true true true true true true true
// true true true true true true true true true true true
    }
    //unbounded knapstack
    
    public static int unboundedknapSack(int val[], int wt[], int capacity) {
        // code here
        int n = val.length;
        int s = capacity;
        int[][] dp = new int[n+1][s+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<s+1;j++){
                if(i == 0 || j == 0)
                   dp[i][j] = 0;
            }
        }
        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<s+1;j++){
                
               //valid 
               if(wt[i-1]<=j){
                   dp[i][j] = Math.max(val[i-1]+dp[i][j-wt[i-1]],dp[i-1][j]);
               }else{
                   dp[i][j] = dp[i-1][j];
               }
            }
        }
        return dp[n][s];
    }
    public static int coinChange(int coins[],int sum){
        int n = coins.length;
        int s = sum;
       int[][] dp = new int[n+1][s+1];
       for(int i = 0;i<n+1;i++){
        for(int j = 0;j<s+1;j++){
            if(i==0 && j == 0) dp[i][j] = 1;
            else if(j == 0) dp[i][j] = 1;
            else if(i == 0) dp[i][j] = 0;
        }
       }
       for(int i = 1;i<n+1;i++){
        for(int j = 1;j<s+1;j++){
           int v = coins[i-1];
           if(v<=j){
            //valid
            dp[i][j] = dp[i][j-v] + dp[i-1][j];
           }else{
            //invalid
            dp[i][j] = dp[i-1][j];
           }
        }
       }
       return dp[n][s];
    }
    //rod cutting (unbounded knapstack)
    public static int rodCutting(int[] length,int[] price,int rodLength){
        int n = length.length;
        int s = rodLength;
        int dp[][] = new int[n+1][s+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<s+1;j++){
                if( i==0 || j == 0) dp[i][j] = 0;
            }
        }

        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<s+1;j++){
                int v = length[i-1];
                if(v<=j){
                    dp[i][j] = Math.max(price[i-1]+dp[i][j-v],dp[i-1][j]);
                }else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][s];
    }


    //Longest Common string(LCS) // recursion

    public static int LCS(String str1,String str2,int n,int m){
        if(n == 0|| m == 0) return 0; //base case
        if(str1.charAt(n-1)==str2.charAt(m-1)) return 1+LCS(str1,str2,n-1,m-1); //same
        else{ //different
            int ans1 = LCS(str1,str2,n-1,m);
            int ans2 = LCS(str1,str2,n,m-1);
            return Math.max(ans1,ans2);
        }
    }

    //Longest Common string(LCS) // memmoization

    public static int LCSMemo(String str1,String str2,int n,int m,int dp[][]){
        if(n == 0|| m == 0) return 0; //base case
        if(dp[n][m]!=-1) return dp[n][m];
        if(str1.charAt(n-1)==str2.charAt(m-1)){
            dp[n][m] = 1+LCSMemo(str1,str2,n-1,m-1,dp);
            return dp[n][m]; //same
        } 
        else{ //different
            int ans1 = LCSMemo(str1,str2,n-1,m,dp);
            int ans2 = LCSMemo(str1,str2,n,m-1,dp);
            dp[n][m] = Math.max(ans1,ans2);
            return dp[n][m];
        }
    }

    //Longest Common string(LCS) // tabulation
    public static int LCSTabu(String str1,String str2){
        int n = str1.length();
        int m = str2.length();
        int dp[][] = new int[n+1][m+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<m+1;j++){
                if(i == 0 || j == 0) dp[i][j] = 0;
            }
        }

        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<m+1;j++){
                if(str1.charAt(i-1)==str2.charAt(j-1)){
                   dp[i][j] = 1+dp[i-1][j-1]; //same
                } 
                else{ //different
                   dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
               }
            }
        }
        return dp[n][m];
    }

    //longest common substring (type of LCS/longest common subsequence)
    public static int LCSub(String s1,String s2){
        int n = s1.length();
        int m = s2.length();
        int dp[][] = new int[n+1][m+1];
        int maxlen = 0;
        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<m+1;j++){
                if(s1.charAt(i-1)==s2.charAt(j-1)){
                   dp[i][j] = 1+dp[i-1][j-1]; //same
                   maxlen = Math.max(maxlen,dp[i][j]);
                } 
                else{ //different
                   dp[i][j] = 0;
               }
            }
        }
        return maxlen;
    }

    //longest increasing subsequence(LIS)

    public static int LIS(int arr[]){
        int n = arr.length;
        HashSet<Integer> pp = new HashSet<>();
        for(int k : arr){
            pp.add(k);
        }
        int arr2[] = new int[pp.size()];
        int s = 0;
        for(int l : pp){
            arr2[s] = l;
            s++;
        }
        Arrays.sort(arr2);



        //LCS
        int m = arr2.length;
        int dp[][] = new int[n+1][m+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<m+1;j++){
                if(i == 0 || j == 0) dp[i][j] = 0;
            }
        }

        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<m+1;j++){
                if(arr[i-1]==arr2[j-1]){
                   dp[i][j] = 1+dp[i-1][j-1]; //same
                } 
                else{ //different
                   dp[i][j] = Math.max(dp[i-1][j],dp[i][j-1]);
               }
            }
        }
        return dp[n][m];

    }

    //Edit Distance(LCS)
    public static int EditDistance(String word1,String word2){
        int n = word1.length();
        int m = word2.length();
        int dp[][] = new int[n+1][m+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<m+1;j++){
                if(i == 0 && j == 0) dp[i][j] = 0;
                else if( i == 0) dp[i][j] = j;
                else if(j == 0) dp[i][j] = i;
            }
        }
        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<m+1;j++){
                if(word1.charAt(i-1)==word2.charAt(j-1)) dp[i][j] = dp[i-1][j-1];
                else{
                    int ans1 = 1  + dp[i][j-1];
                    int ans2 = 1 + dp[i-1][j];
                    int ans3 = 1+dp[i-1][j-1];
                    dp[i][j] = Math.min(Math.min(ans1,ans2),ans3);
                }
            }
        }

        return dp[n][m];
    }

    //string conversion
    public static  void StringConversion(String p1,String p2){
        int lcsLen = LCSTabu(p1,p2);
        int delOperation = p1.length()-lcsLen;
        int addOperation = p2.length()-lcsLen;
        System.out.println("number of delete operation required "+delOperation+" number of add operation required "+addOperation);
    }

    //wildcard matching
    public static boolean WCM(String text,String pattern){
        int n = text.length();
        int m = pattern.length();
        boolean dp[][] = new boolean[n+1][m+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<m+1;j++){
                if(i == 0 && j == 0) dp[i][j] = true;
                else if(j == 0) dp[i][j] = false;
                else if(i==0){
                    if(pattern.charAt(j-1)=='*') dp[0][j] = dp[0][j-1];
                    else dp[i][j] = false;
                }
            }
        }
        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<m+1;j++){
                if(text.charAt(i-1)==pattern.charAt(j-1)) dp[i][j] = dp[i-1][j-1];
                else if(pattern.charAt(j-1)=='?') dp[i][j] = dp[i-1][j-1];
                else if(pattern.charAt(j-1)=='*'){
                    boolean ans1 = dp[i][j-1];
                    boolean ans2 = dp[i-1][j];
                    dp[i][j] = ans1 || ans2;
                }
                else dp[i][j] = false;
            }
        }
        return dp[n][m];
    }

    //catalan number recursion
    public static int catalanRec(int n){
        if(n == 0 || n == 1) return 1;
        int ans = 0;
        for(int i = 0;i<=n-1;i++){
            ans+=catalanRec(i)*catalanRec(n-i-1);
        }
        return ans;
    }
    //catalan number memoization
    public static int catalanMemo(int n,int dp[]){
        if(n == 0 || n == 1)return 1;
        if(dp[n] != 0) return dp[n];
        int ans = 0;
        for(int i = 0;i<=n-1;i++){
            ans+=catalanMemo(i,dp)*catalanMemo(n-i-1,dp);
        }
        dp[n] = ans;
        return dp[n];
    }
    //catalan number tabulation
    public static int catalanTabu(int n){
        int dp[] = new int[n+1];
        dp[0] = 1;
        dp[1] = 1;
        for(int i = 2;i<=n;i++){
            dp[i] = 0;
            for(int j = 0;j<i;j++){
                dp[i]+= dp[j]*dp[i-j-1];

            }
        }
        return dp[n];
    }

    //MCM -- minimum cost of matrix multiplication -- recursion
    public static int MCM(int arr[],int i,int j){
        if(i == j) return 0;
        int ans = Integer.MAX_VALUE;
        for(int k = i;k<=j-1;k++){
            int cost1 = MCM(arr,i,k);
            int cost2 = MCM(arr,k+1,j);
            int cost3 = arr[i-1]*arr[k]*arr[j];
            int finalCost = cost1 + cost2 + cost3;
            ans = Math.min(ans,finalCost);

        }
        return ans;
    }

    //MCM -- minimum cost of matrix multiplication -- memoization
    public static int MCMMemo(int arr[],int i,int j,int dp[][]){
        if(i == j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int ans = Integer.MAX_VALUE;
        for(int k = i;k<=j-1;k++){
            int cost1 = MCMMemo(arr,i,k,dp);
            int cost2 = MCMMemo(arr,k+1,j,dp);
            int cost3 = arr[i-1]*arr[k]*arr[j];
            int finalCost = cost1 + cost2 + cost3;
            ans = Math.min(ans,finalCost);

        }
        dp[i][j] = ans;
        return dp[i][j];
    }

    //MCM tabulation
    public static int MCMTabu(int arr[]){
        int n = arr.length;
        int dp[][] = new int[n][n];
        for(int i = 0;i<n;i++) dp[i][i] = 0;
        for( int len = 2;len<=n-1;len++){
            for(int i = 1;i<=n-len;i++){
                int j = i+len-1;
                dp[i][j] = Integer.MAX_VALUE;
                for(int k = i;k<=j-1;k++){
                    int cost1 = dp[i][k];
                    int cost2 = dp[k+1][j];
                   int cost3 = arr[i-1]*arr[k]*arr[j];
                   int finalCost = cost1 + cost2 + cost3;
                  dp[i][j] = Math.min(dp[i][j],finalCost);
                }
            }
        }
        return  dp[1][n-1];
    }

    //Minimum array partitioning
    public  static int MinimumPartitioning(int arr[]){
        int n = arr.length;
        int sum = 0;
        for(int i = 0;i<n;i++){
            sum+=arr[i];
        }
        int sum1 = sum/2;
        int dp[][] = new int[n+1][sum1+1];
        for(int i = 0;i<n+1;i++){
            for(int j = 0;j<sum1+1;j++){
                if(i==0 || j ==0)dp[i][j] = 0;
            }
        }
        for(int i = 1;i<n+1;i++){
            for(int j = 1;j<sum1+1;j++){
                
                int weight = arr[i-1]; //weight of i th element
                int value = arr[i-1]; //value of j th element
                if(weight<=j){
                    int includeProfit = value + dp[i-1][j-weight]; //including profit of current element and looking for i - 1 elements
                    int excludeProfit = dp[i-1][j]; //excluding profit of current element and looking for other i-1 elements
                    dp[i][j] = Math.max(includeProfit,excludeProfit);
                }else{ //invalid
                   int excludeProfit = dp[i-1][j];
                   dp[i][j] = dp[i-1][j];
                }

            }
        }
        int sum2 = sum - dp[n][sum1];
        return Math.abs(sum2-dp[n][sum1]);
    }
    //minimum array jumps
    public static int minimumJumps(int arr[]){
        int  n = arr.length;
        int dp[] = new int[n];
        Arrays.fill(dp,-1);
        dp[n-1] = 0;
        for(int i = n-2;i>=0;i--){
            int steps = arr[i];
            int ans = Integer.MAX_VALUE;
            for(int j = i+1;j<=i+steps && j<n;j++){
                if(dp[j]!= -1){
                    ans = Math.min(ans,dp[j]+1);
                }
            }
            if(ans != Integer.MAX_VALUE) dp[i] = ans;
        }
        return dp[0];
    }
    public static void main(String args[]){
        int n = 5;
        int[] f = new int[n+1]; //as we are calculating value from 0 to n so the array size is n+1
        System.out.println("The fibonacci number at 5 is "+fibonacci(n,f));
        System.out.println(fibonacciTabulation(5));
        //climbing stairs - recursion
        System.out.println(countWays(5));//8
        System.out.println(countWaysTab(5));//8
        int[] ff = new int[6];
        System.out.println(countWaysVariation(5,ff));
        //knapstack -- recursion
        int val[] = {15,14,10,45,30};
        int wt[] = {2,5,1,3,4};
        int W = 7;
        int np = val.length;
        System.out.println(knapstack(val,wt,W,np)); //75
        //knapstack -- memoization
        int dp[][] = new int[n+1][W+1];
        for(int i = 0;i<dp.length;i++){
            for(int j = 0;j<dp[0].length;j++){
                dp[i][j] = -1;
            }
        }
        System.out.println(knapstackMemo(val,wt,W,np,dp));
        //knapstack tabulation
        System.out.println(knapstackTabulation(val,wt,W));

        //target sum(tabulation--0/1 knapstack)
        int[] nums={4,2,7,1,3};
        int Sum = 10;
        System.out.println(targetSum(nums,Sum));

        //unbounded knapstack
        int val1[] = {1,1};
        int wt1[] = {2,1};
        System.out.println(unboundedknapSack(val1,wt1,3)); //3

        //coin change-tabulation- (type of unbounded knapstack)
        int[] coins = {2,5,3,6};
        int sumc = 10;
        System.out.println(coinChange(coins,sumc)); //5

        //rod cutting (unbounded knapstack)
        int rodLength = 8;
        int length[] = {1,2,3,4,5,6,7,8};
        int price[] = {1,5,8,9,10,17,17,20};
        System.out.println(rodCutting(length,price,rodLength));


        //Longest Common string(LCS) // recursion
        String str1 = "abcde";
        String str2 = "ace";
        System.out.println(LCS(str1,str2,str1.length(),str2.length()));
        //Longest Common string(LCS) // memoization
        int dpp[][] = new int[str1.length()+1][str2.length()+1];
        for(int i = 0;i<dpp.length;i++){
            for(int j = 0;j<dpp[0].length;j++){
                dpp[i][j] = -1;
            }
        }
        System.out.println(LCSMemo(str1,str2,str1.length(),str2.length(),dpp));

        //Longest Common string(LCS) // tabulation
        System.out.println(LCSTabu(str1,str2));


        //longest common substring (type of LCS/longest common subsequence)
        String text1 = "ABCDE";
        String text2 = "ABCGE";
        System.out.println(LCSub(text1,text2));

        //longest increasing subsequence 
        int arrp[] = {50,3,10,7,40,80};
        System.out.println(LIS(arrp));

        //edit distance (LCS)
         String word1 = "intention";
         String word2 = "execution";
         System.out.println(EditDistance(word1,word2));

         //String Conversion
         String p1 = "pear";
         String p2 = "sea";
         StringConversion(p1,p2); //number of delete operation required 2 number of add operation required 1

         //wild card matching
         String text = "baaabab";
         String pattern = "*****ba*****ab";
         System.out.println(WCM(text,pattern));

         //catalan number recursion
         int cnn = 4;
         System.out.println(catalanRec(cnn)); //14
         //catalan memoization
         int cmm = 4;
         int dpk[] = new int[cmm+1];
         System.out.println(catalanMemo(cmm,dpk));

         //catalan number tabulation 
         System.out.println(catalanTabu(4));

         //MCM (minimum cost for matrix multiplication) -- recursion
         int MCMarr[] = {1,2,3,4,3};
         int MCMarrsize = MCMarr.length;
         System.out.println(MCM(MCMarr,1,MCMarrsize-1)); //30

         //MCM memoization
         int MCMDP[][]  = new int[MCMarrsize][MCMarrsize];
         for(int i = 0;i<MCMarrsize;i++){
            for(int j = 0;j<MCMarrsize;j++){
                MCMDP[i][j] = -1;
            }
         }
         System.out.println(MCMMemo(MCMarr,1,MCMarrsize-1,MCMDP));
         
         //MCM tabulation
         System.out.println(MCMTabu(MCMarr));

         //minimum array partitioning
         int arrmin[] = {1,5,6,11};
         System.out.println(MinimumPartitioning(arrmin));

        //minimum array jumps
        int arrjumps[] = {2,3,1,1,4};
        System.out.println(minimumJumps(arrjumps));


        


    }
}