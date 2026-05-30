public class friendsPairing {
    public static int pairingWays(int n){
        //base case
        if(n==1 || n == 2){
            return n;
        }
        //choice
        //single
        int ps1 = pairingWays(n-1);
        //pair
        int pp1 = pairingWays(n-2);
        int pairWays = (n-1)*pp1 ; 


        int totalWays = ps1 + pairWays ; 
        return totalWays ;
    }
    public static void main(String[] args) {
       System.out.print(pairingWays(2));//2
       System.out.print(pairingWays(3));//4
    }
}