class MultipleInheritanceUsingInterface{
    public static void main(String args[]){
      Bear pp =new Bear();
      pp.herb();
      pp.carb();
    }
}

interface Herbivore{
   public void herb();
}
interface Carnivore{
 public void carb();
}

class Bear implements Herbivore,Carnivore{
   public void herb(){
    System.out.println("eat herb");
   }
   public void carb(){
    System.out.println("eat carb");
   }

}

//for classes multiple inheritance is not allowed
// class A {}
// class B {}
// class C extends A, B {} ❌  // Not allowed
