public class TwoParameterPassing{
    public static void swap(int x,int y){
        int temp = x;
        x = y;
        y = temp;
        System.out.println(x + " "+ y);
    }
    //generic method for swap
     public static <T> void swapGeneric(T x,T y){
        T temp = x;
        x = y;
        y = temp;
        System.out.println(x + " "+ y);
    }
    public static void main(String[] args) {
        // int a = 11;
        // int b = 22;
        // swap(a,b);  //error ---  implicitly declared classes are a preview feature and are disabled by default.
        Integer a = new Integer(11);
        Integer b = new Integer(22);
        swapGeneric(a,b);
        

    }
}