// [5]Create a Java program to demonstrate method overriding with a subclass that
// overrides a method from an abstract class and changes the parameter list to
// accept a variable number of arguments
abstract class Calculator{
    abstract int sum(int a ,int b);
}
class AdvanceCalculator extends Calculator{
    int sum(int a,int b){
        return a+b;
    }
    int sum(int... numbers){
        int t = 0;
        for(int k : numbers){
            t+=k;
        }
        return t;
    }
}
class Qs5{
    public static void main(String args[]){
        AdvanceCalculator ac = new AdvanceCalculator();
        System.out.println(ac.sum(20,30));
         System.out.println(ac.sum(20,30,40));
          System.out.println(ac.sum(20,30,40,50));
    }
}