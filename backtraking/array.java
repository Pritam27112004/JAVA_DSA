//using backtraking technique on array

public class array {
    public static void changeArray(int arr[],int i, int val){
    //here i is first index and val is value provided to the first index
     //base case 
     if(i == arr.length){
        printArray(arr);
        return;
     }

     //recursion
     //assign the value
     arr[i] = val;
     //call the function for next index element
     changeArray(arr,i+1,val+1);
     //decreasing by 2
     arr[i] = arr[i]-2;
    //1 2 3 4 5 
    //-1 0 1 2 3
    }
    //printing array
    public static void printArray(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
       int arr[] = new int[5];
       changeArray(arr,0,1);
       printArray(arr);

    }
}