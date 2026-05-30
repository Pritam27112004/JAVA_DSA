public class inheritance{
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();//Animal is eating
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

//derived class
class Fish extends Animal{
    //properties
    int fines;
    void swim(){
        System.out.println("Fish is swimming");
    }

}