public class multilevel_Inheritance {
    public static void main(String[] args) {
          Dog dobby = new Dog();
          dobby.color = "Brown";
            dobby.legs = 4;
            dobby.eat();//Animal is eating
            System.out.println(dobby.legs);//4 
    }
}

//base class
class Animal{
    //properties
    String color;
    //functions
    void eat(){
        System.out.println("Animal is eating");
    }
    void sleep(){
        System.out.println("Animal is sleeping");
    }
}
//derived class 1
class Mamals extends Animal{
    //properties
    int legs;

}
//derived class 2
class Dog extends Mamals{
    String Brid;
    void bark(){
        System.out.println("Dog is barking");
    }
}