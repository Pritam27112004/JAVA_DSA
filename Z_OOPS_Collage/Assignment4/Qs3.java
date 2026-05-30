// 3) Write a program to check how the constructor of the base class is
// called.
class Targaryen{
    Targaryen(){
        System.out.println("Targaryen");
    }
}
class Rhaegar extends Targaryen{
      Rhaegar(){
        System.out.println("Rhaegar");
      }
}
class JohnSnow extends Rhaegar{
    JohnSnow(){
        System.out.println("JohnSnow");
    }
}
class Qs3{
    public static void main(String args[]){
        JohnSnow js = new JohnSnow();
// Targaryen
// Rhaegar
// JohnSnow
    }
}