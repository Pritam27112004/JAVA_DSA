// 1) Write a program to implement a class coordinate with a method to display the
// values of member variables. Assign the values of the member variable inside the
// main method.Use new this time.
class Ques1{
    int height;
    int width;
    Ques1(int h,int w){
        this.height = h;
        this.width = w;
    }
    void display(){
        System.out.println("height is "+height+" width is "+width);
    }
}
// 2) Write a program to define a class student with name, roll, and marks as member
// variables without any constructor with a method to display values of member
// variables. Check the output of the program.
class Student{
    String Name;
    int roll;
    int marks;
    void display(){
        System.out.println("Name is "+Name+" roll is "+roll+" marks is "+marks);
    }
}
// 3) Write a program to implement a class coordinate with a method to display the
// values of member variables. Use object reference variable. Compare two
// coordinates for equality.
class Coordinate{
    int x;
    int y;
    Coordinate(int x,int y){
        this.x = x;
        this.y = y;
    }
    void display(){
        System.out.println("( "+x+","+y+" )");
    }
    boolean equality(Coordinate c2){
        return ((this.x==c2.x) && (this.y==c2.y));
    }
}
// 6) Write a program to show call by reference using member variables of an object.
class Number{
    int value;
}
// 7) Work with default and public member variables of a class. Set values and
// display values from main().
class Sample {
    // default access (no keyword)
    int defaultVar;

    // public access
    public int publicVar;
}
public class QS{
    // 4) Write a program to work with literals.
    public static void Ques4(){
        int a = 10;      // 10 is an integer literal
int b = 0;
int c = -25;
int bin = 0b1010;   // binary (10)
int oct = 012;     // octal (10)
int hex = 0xA;     // hexadecimal (10)
float f = 3.14f;    // f is required for float
double d = 3.14;   // default is double
char ch = 'A';
char digit = '5';
char symbol = '#';
String name = "Pritam";   // "Pritam" is a string literal
boolean isJavaFun = true;
boolean isCold = false;
String s = null;
    }
    // 5) Write a program to find out the factorial of a number using recursion.
    public static int fact(int n){
        if(n == 0) return 1;
        return n*fact(n-1);
    }
    // 6) Write a program to show call by reference using member variables of an object.
    public static void change(Number n){
        n.value = 10;
    }
    public static void main(String args[]){
       Ques1 pp = new Ques1(5,6);
       pp.display();
       //Student std1 = new Student("Pritam",20,99); //error no constractor
      Student std1 = new Student();
      std1.Name = "Pritam";
      std1.roll = 20;
      std1.marks = 99;
       std1.display();
       Coordinate c1 = new Coordinate(2,5);
       Coordinate c2 = new Coordinate(5,8);
       Coordinate c3 = new Coordinate(2,5);
       c1.display();
       c2.display();
       System.out.println(c1.equality(c3));
       System.out.println(fact(5));
    //    6) Write a program to show call by reference using member variables of an object.
    Number kk = new Number();
    kk.value = 100;
    System.out.println("Before changing the value the value is "+kk.value);
    change(kk);
    System.out.println("After method call and passing object reference "+kk.value);
//     7) Work with default and public member variables of a class. Set values and
// display values from main().
Sample obj = new Sample();

        // Setting values from main()
        obj.defaultVar = 10;   // default member
        obj.publicVar = 20;    // public member

        // Displaying values
        System.out.println("Default Variable: " + obj.defaultVar);
        System.out.println("Public Variable: " + obj.publicVar);
    }
}