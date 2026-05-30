//2) Write a program to implement multilevel inheritance.
class Targaryen{
    int fight;
    boolean villarianBloodl;
    public Targaryen(int fight,boolean villarianBloodl){
        this.fight = fight;
        this.villarianBloodl = villarianBloodl;
    }
    void words(){
        System.out.println("Fire and Blood, fight : "+this.fight);
    }
}
class Rhaegar extends Targaryen{
      int patience;
      public Rhaegar(int fight,boolean villarianBloodl,int patience){
        super(fight,villarianBloodl);
        this.patience = patience;
      }
      void Rhaegar(){
        System.out.println("i have patience : "+this.patience);
      }
}
class JohnSnow extends Rhaegar{
    boolean KingOfTheNorth;
     public JohnSnow(int fight,boolean villarianBloodl,int patience,boolean KingOfTheNorth){
        super(fight,villarianBloodl,patience);
        this.KingOfTheNorth = KingOfTheNorth;
      }
     void King(){
        System.out.println("i am the king of the North : "+this.KingOfTheNorth);
     }
}
class Qs2{
    public static void main(String args[]){
        JohnSnow js = new JohnSnow(100,true,100,true);
        js.words();//Fire and Blood, fight : 100
        js.Rhaegar();//i have patience : 100
        js.King();//i am the king of the North : true

    }
}