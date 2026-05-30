public class oddeven {
    public static void checkOddEven(int n){
        int bitmask = 1;
        if((n & bitmask)==0){
            System.out.println("Even");
        }else{
            System.out.println("Odd");
        }
    }
    public static void main(String[] args) {
        checkOddEven(3);
        checkOddEven(4);
        checkOddEven(5);
        
    }
}
//question here the & operator is compairing between binarry numbers but i have entered decimal number ?
//🤔 Why can we use bitwise & with a decimal number?
//Even though you write numbers in decimal (like 3, 4, 5), the Java compiler and CPU internally represent all integers in binary form (typically 32-bit for int).
//Java automatically:
//Converts n into its binary representation,
//Performs the bitwise AND operation bit-by-bit,
//And gives back the result in binary, which is interpreted back as a decimal.