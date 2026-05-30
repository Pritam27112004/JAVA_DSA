//[3]Write programs to work with final keyword.
class Circle{
    int r;
    final float pi = 3.14f;
    public Circle(int r){
        this.r = r;
    }
}

class Qs3{
    public static void main(String args[]){
         Circle c = new Circle(20);
         c.pi = 2.1f; // cannot assign a value to final variable pi
    }  
}