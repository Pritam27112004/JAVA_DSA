class SuperKeyword{
    public static void main(String args[]){
        Horse h = new Horse(); 
        System.out.println(h.color); //brown
//         Animal class is called
// Horse class is called

//Note if we dont write super in Horse still same things gonna be printed
//as java by default uses super in the Horse 

    }
}
class Animal{
    String color;
    Animal(){
    System.out.println("Animal class is called");
    
    }
}
class Horse extends Animal{
   
    Horse(){
        super();
         super.color = "brown";
      System.out.println("Horse class is called");
    }
}