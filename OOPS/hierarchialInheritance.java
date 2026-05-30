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
class Birds extends Animal{
    //properties
    int wings;
    //functions
    void fly(){
        System.out.println("Bird is flying");
    }
}
class Fish extends Animal{
    //properties
    int fins;
    //functions
    void swim(){
        System.out.println("Fish is swimming");
    }
}