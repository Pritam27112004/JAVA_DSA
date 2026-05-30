//swapping of two objects 
class Person{
    String name;
    float marks;
    Person(String name,float marks){
        this.name = name;
        this.marks = marks;
    }
}
public class ThreeSwappingOfObjects{
    public static void swapObj(Object x,Object y){
        Object temp = x;
        x = y;
        y = temp;
        System.out.println(x); //Person@7344699f
        System.out.println(y); //Person@251a69d7

    }
    public static void main(String args[]){
        Person p1 = new Person("Rahul", 90.0f);
        Person p2 = new Person("Rohan", 85.0f);
        System.out.println(p1); //Person@251a69d7
        System.out.println(p2); //Person@7344699f
        swapObj(p1,p2); 

    }

}