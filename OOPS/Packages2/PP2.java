import School.Classsh.Avg;
import School.Classsh.Performance;
public class PP2{
    public static void main(String args[]){
        int x = 20;
        int y = 20;
        int z = 20;
        int p = 90;
        Avg aa = new Avg(x,y,z);
        Performance pp = new Performance(p);
        System.out.println(aa.avgg());
        System.out.println(pp.perform());
    }
}