class AbstractionInheritanceOrder{
    public static void main(String args[]){
       Mustang m = new Mustang();
       //calling order = animal -> horse -> mustang
// animal class called
// Horse class called
// class Mustang is called
    }
}
abstract class Animal{
   Animal(){
    System.out.println("animal class called");
   }
}
class Horse extends Animal{
    Horse(){
        System.out.println("Horse class called");
    }
}
class Mustang extends Horse{
    Mustang(){
        System.out.println("class Mustang is called");
    }
}