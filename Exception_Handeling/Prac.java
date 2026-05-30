import java.util.*;
class Prac{
    public static void main(String args[]){
        // int a,b,c;
        // int x,y;
        // a = 20;
        // b = 10;
        // c = 10;
        // try{
        //     x = a/(b-c);
        //     System.out.println(x);
        // }catch(ArithmeticException e){
        //     System.out.println("zero division");
        // }
        // finally{
        //     System.out.println("finally : always execute");
        // }
        // y = a/(b+c);
        // System.out.println(y);


        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);
        //arr.remove(0);//index
        System.out.println(arr);
        Collections.sort(arr,Collections.reverseOrder());
        System.out.println(arr);

    }
}
