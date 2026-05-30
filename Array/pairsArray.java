import java.util.*;
public class pairsArray{
    public static void printPairs(int numbers[]){
        for(int i = 0;i<numbers.length;i++){
            for(int j = i+1;j<numbers.length;j++){
                //pairs
                System.out.print("(" + numbers[i] + "," + numbers[j] + ")");
                System.out.print(" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int numbers[]={2,4,6,8,10};
        printPairs(numbers);

    }
}