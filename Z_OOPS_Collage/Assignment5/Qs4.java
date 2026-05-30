// [4]Create a Java program to demonstrate method overriding with a subclass that
// overrides a method from an interface and implements the same method with
// different behavior.
interface Animal{
    void bloodType();
}
class Human implements Animal{
    @Override
    public void bloodType(){
        System.out.println("Warm Blooded");
    }
}
class Qs4{
    public static void main(String args[]){
         Human hm = new Human();
         hm.bloodType();
    }
}