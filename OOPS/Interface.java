class Interface{
    public static void main(String args[]){
        //hierarchial inheritance

      Queen q = new Queen();
      q.move(); //Queen has up,down,left,right,diagonal moves (in all 4 directions)

      //multiple inheritance
      C cc = new C();
      cc.display();
      cc.show();
    }
}
//for hierarchial inheritance
interface ChessPlayer{
    void move();  //by default public abstract
}
class Queen implements ChessPlayer{
    public void move(){
        System.out.println("Queen has up,down,left,right,diagonal moves (in all 4 directions)");
    }
}
class Rook implements ChessPlayer{
    public void move(){
        System.out.println("Queen has up,down,left,right moves (in all 4 directions)");
    }
}
class King implements ChessPlayer{
    public void move(){
        System.out.println("Queen has up,down,left,right,diagonal moves (by 1 step)");
    }
}

//for multiple inheritance - one class implements other multiple class
interface A{
    void display();
}
interface B{
    void show();
}
class C implements A,B{
    public void display(){
        System.out.println("hiii");
    }
    public  void show(){
        System.out.println("bfsf");
    }
}