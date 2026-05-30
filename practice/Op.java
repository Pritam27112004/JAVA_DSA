class Op{
    public static void main(String args[]){
     Dog kk = new Dog();
     kk.name = "pp";
     kk.color = "blue";
    System.out.print(kk.name);
    kk.walk();
    }
}

 class Mammals{
    String name;
    String color;
    void walk(){
        System.out.println("Dog is walking");
    }
}
class Dog extends Mammals{
   
}


