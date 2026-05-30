package School.Classsh;
public class Avg{
    int x;
    int y;
    int z;
    public Avg(int x,int y,int z){
        this.x = x;
        this.y = y;
        this.z = z;
    }
    public int avgg(){
        return (this.x+this.y+this.z)/3;
    }
}