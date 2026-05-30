public class qs {
    //printing from 10 to 1 using recursion
    public static void printnum(int n){
        if (n==1){
            System.out.println(n);
              return;
        }else{
            System.out.println(n+" ");
            printnum(n-1);
        }
    }
    //printing numbers in increasing order
    public static void printInc(int n){
        
        if (n==1){
            System.out.println(n);
              return;
        }else{
            printInc(n-1);
            System.out.println(n+" ");
        }
        
    }
    //factorial of n
    public static int fact(int n){
        if(n==0){
            return 1;
        }else{
            return n*fact(n-1);
        }
    }
    //sum of n natural numbers
    public static int sum(int n){
        if(n==1){
            return 1;
        }
        return n+sum(n-1);
    }
    //print nth fibbonaci number
     public static int fib(int n){
         int fibNminusOne;
         int fibNminusTwo;
         int fib_N;
        if(n==0 || n == 1){
            return n;
        }else{
            fibNminusOne =  fib(n-1);
            fibNminusTwo = fib(n-2);
            fib_N = fibNminusOne + fibNminusTwo;
            return fib_N;
        }
     }
     //checking sorted array
     public static boolean isSort(int arr[],int i){//here i is the starting point from where weare starting the comperison
         if(i == arr.length-1){
            return true;
         }
         if(arr[i]>arr[i+1]){
            return false;
         }
         return isSort(arr,i+1);
     }
     //finding first occurance of an element
     public static int firstOcc(int arr[],int key,int i){
        if(i==arr.length-1){
            return -1;
        }
        if(arr[i]==key){
            return i;
        }
        return firstOcc(arr,key,i+1);
     }
     //finding last occurance
     public static int lastOccurance(int arr[],int key,int i){
        if(i==arr.length){
            return -1;
        }
        int isFound = lastOccurance(arr,key,i+1);
        if(arr[i]==key && isFound == -1){
            return i;
        }
        return isFound;
     }
     //calculating power 
      //time complexity bigO(n)
     public static int power(int x,int n){
        if(n==0){
            return 1;
        }
        return x * power(x,(n-1));

     }
     //calculating power --- optimised code
     public static int optimisedPower(int x,int n){
        if(n==0){
            return 1;
        }
        //int halfPower = optimisedPower(x,n/2) * optimisedPower(x,n/2);//calling same function twice so the TC O(n)
        int halfPower = optimisedPower(x,n/2);
        int halfPowerSq = halfPower*halfPower ;//calling the function once TC O(logN)
        if(n%2!=0){
            return x * halfPowerSq;
        }
        return halfPowerSq;
     }
    public static void main(String[] args) {
        int n = 10;
        //printnum(n);
       // printInc(5);
       System.out.println(fact(5));
       System.out.println(sum(5));
       System.out.println(fib(5));//5
        System.out.println(fib(23));
         System.out.println(fib(24));
          System.out.println(fib(25));
           System.out.println(fib(26));
            System.out.println(fib(27));
             System.out.println(fib(28));
           // 28657
           // 46368
           // 75025
           // 121393
           // 196418
           // 317811
         int arr[] = {1,2,3,4,5};
         System.out.print(isSort(arr,0));//true
         int ap[] ={3,2,34,4};
         System.out.print(isSort(ap,0));//false 
         System.out.println(firstOcc(arr,4,0));//3
         int pp[] = {1,2,3,4,2};
         System.out.println(lastOccurance(pp,2,0));//4
         int pp2[] = {5,5,5,5,5};
         System.out.println(lastOccurance(pp2,5,0));//4
         System.out.println(power(2,10));//1024
         System.out.println(optimisedPower(2,10));//1024


         
    }
}
