import java.util.*;
class Obj{
        public int x;
        public int y;
         Obj(int x,int y){
            this.x = x;
            this.y = y;
        }
        boolean equalsTo(Obj obj){
            return ((obj.x == this.x) && (obj.y == this.y));
        }
    }
class Change{
    int xp;
    Change(int xp){
          this.xp = xp;
    }
    void changeNo(Change xp){
        this.xp = this.xp+100;
    }
}
class SS{
    int x;
    SS(int x){
        this.x = x;
    }
    void swap(SS p){
        int temp = p.x;
        p.x = this.x;
        this.x = temp;
    }
}
class Day2{
    public static void swap(Integer i,Integer j){
        Integer temp = new Integer(i);
        i = j;
        j = temp;
    }
    public static void main(String args[]){
           Obj ob1 = new Obj(2,2);
           Obj ob2 = new Obj(3,3);
           Obj ob3 = new Obj(2,2);
           System.out.println(ob1.equalsTo(ob2)); //false
           System.out.println(ob1.equalsTo(ob3)); //true
           Change Val = new Change(10);
           System.out.println("the value before passing to method "+ Val.xp);
           //Val.changeNo();
           //System.out.println("the value before passing to method "+ Val.xp);
            Integer i = new Integer(10);
            Integer j = new Integer(20);
           System.out.println(i+" "+j);
           swap(i,j);
           System.out.println(i+" "+j);

           SS m = new SS(10);
           SS k = new SS(20);
           System.out.println(m.x+" "+k.x);
           m.swap(k);
           System.out.println(m.x+" "+k.x);
    }
}