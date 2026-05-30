//method overloading(same function with multiple parameters)
public class polymorphism {
    public static void main(String[] args) {
        //example of method overloading
    calculator calculate = new calculator();
        System.out.println(calculate.sum(5, 10)); //15
        System.out.println(calculate.sum(5.5f, 10.5f)); //16.0
        System.out.println(calculate.sum(5, 10, 15)); //30

        //example of method overriding
        Deer d = new Deer();
        d.eat(); //Deer eats grass
        Animal a = new Animal();
        a.eat(); //Animal eats anything
    }
}
class calculator{
    int sum(int a, int b){
        return a + b;
    }
    float sum(float a, float b){
        return a + b;
    }
    int sum(int a, int b, int c){
        return a + b + c;
    }
}

//method overriding(same function but different function)
class Animal{
    void eat(){
        System.out.print("Animal eats anything");
    }

}
class Deer extends Animal{
    @Override
    void eat(){
        System.out.print("Deer eats grass");
    }
}