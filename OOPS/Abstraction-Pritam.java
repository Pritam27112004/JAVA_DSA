//Abstract class
public class Abstraction{
    public static void main(String[] args) {
      Horse h = new Horse();
      h.eat();//Animal is eating 
        h.walk(); //Horse is walking 
        Chicken c = new Chicken();
        c.eat(); //Animal is eating
        c.walk(); //Chicken is walking
        h.changeColor(); //brown dark
        System.out.println(h.color); //brown dark
        System.out.println(c.color); //brown //by default uses the abstract class value
       // Animal a = new Animal();//Animal is abstract; cannot be instantiated
    }
}

//abstract class
abstract class Animal{
    //constractor
    String color;
    Animal(){
      color = "brown";
    }
    //non abstract method
    void eat(){
        System.out.println("Animal is eating");
    }
    //abstract method
    abstract void walk();//as it is a abstract class thats
    //why it dosent have any implementation/code inside it

}

class Horse extends Animal{
    //implementation of abstract method
    void changeColor(){
        color = "brown dark";
    }
    void walk(){
        System.out.println("Horse is walking");
    }
}
class Chicken extends Animal{
    //implementation of abstract method
    
    void walk(){
        System.out.println("Chicken is walking");
    }
}
