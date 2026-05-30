public class operations {
    //acessing ith bit of a number
    public static int getIthBit(int n, int i){
        if((n & (1<<i)) == 0){
            return 0 ;
        } else {
            return 1;
        }
    }
    //setting ith bit
    public static int setIthBit(int n,int i){
        int bitMask = 1<<i;
        n = n | bitMask;
        return n;
    }
    //clearing ith bit
    public static int clearIthBit(int n , int i){
        int bitMask = 1<<i;
        n = n ^ bitMask;
        return n;

    }
    public static int clearIthBit2(int n,int i){
        int bitMask = ~(1<<i);
        n = n & bitMask;
        return n;
    }
    //updating ith bit
    public static int updateIthBit(int n ,int i,int updateValue){ //updateValue should be 1/0
          if(updateValue == 0){
            return clearIthBit(n,i);

          }else{
            return setIthBit(n,i);
          }
    }
    public static int updateIthBit2(int n ,int i,int updateValue){
        clearIthBit2(n,i);
        int bitMask = updateValue << i;
        return n | bitMask ;
    }
    //clering last i bits 
    public static int clearLastIBits(int n, int i){
        int bitMask = (~0) << i;
        return n & bitMask;
    }
    //clear range of bits
    public static int clearRangeOfBits(int n, int i, int j){
        int a = ((~0)<<(j+1));
        int b = ((1<<i)-1) ;
        int bitMask = a | b;
        return n & bitMask;
    }
    //check if a number is power of two or not
    public static boolean powerOfTwo(int n){
        return (n&(n-1)) == 0;
    }
    //count number of setbits(1) in a number
    public static int countSetBits(int n){
        int count = 0;
        while(n>0){
            if((n&1)!= 0){ //checking least significant bit
                count++; //if lsb is 1 the increase the count 
            }
            n =  n >> 1; //right shift the number to check next bit
        }
        return count;
    }
    //calculating fast exponentiation of a number
    public static int fastExponentiation(int a, int n ){
        int ans = 1;
        while(n>0){
            if((n&1)!=0){//checking LSB
                ans = ans * a;

            }
            a = a * a; 
            n = n>>1;
        }
        return ans;
    }

    public static void main(String[] args) {
        getIthBit(5,1); //0
        setIthBit(10,2);//14
        clearIthBit(10,3);//2
        clearIthBit(10,1);//8
        clearIthBit2(10,1);//8
        System.out.println(updateIthBit(10,2,0));//14
        System.out.println(updateIthBit2(10,2,1));//14
        System.out.println(clearLastIBits(15,2));//12
        System.out.println(clearRangeOfBits(10,2,4));//2
        System.out.println(powerOfTwo(9)); //false
        System.out.println(countSetBits(10));//2
        System.out.println(fastExponentiation(3,5));//243


    }
}