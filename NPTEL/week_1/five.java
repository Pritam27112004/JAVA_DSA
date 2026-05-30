//program to handle array of integer using generic class
class SpecificArrayInt{
    //declaring the array
    int a[]; //array of integers
    //constractor to load array
    public SpecificArrayInt(int a[]){
        this.a = a;
    }
    //method to print the array elements
    public void printArray(){
        for(int x : a){
            System.out.print(x + " ");
        }
    }
    //reverse tyhe array
    void reverseArray(){
       for(int i = 0, j = a.length - 1; i < j; i++, j--) {
       int temp = a[i];
       a[i] = a[j];
       a[j] = temp;
}

    }

}

class five{
    public static void main(String args[]){
        int[] arr = {1,2,3,4,5};
        SpecificArrayInt a = new SpecificArrayInt(arr);
        a.printArray(); //1 2 3 4 5 
    }
}

//now we need to create the same ckass for each individual datatype
//so lets make a generic class to handle any data type