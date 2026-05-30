class Animal{
    String name;
    void bark(){
        System.out.println("i can bark");
    }
}
class Lion extends Animal{
    void display(){
        System.out.println("My name "+ name);
    }
}
class Inherit{

     public static void main(String args[]){
        Lion ll = new Lion();
        ll.name = "Shiva";
        ll.display();
        ll.bark();
     }
}