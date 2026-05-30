public class OOPS{
  public static void main(String args[]){
    //creating class
    Pen p1 = new Pen();
    p1.changeColor("Blue");
    System.out.println("Pen color: " + p1.color);//Pen color: Blue
    p1.changeTip(5);
    System.out.println("Pen tip: " + p1.tip);//Pen tip: 5
    p1.changeColor("yellow");
    System.out.println("Pen color: " + p1.color);//Pen color: yellow
    p1.color "Red";
    System.out.println("Pen color: " + p1.color);//Pen color: Red
  }
}

class Pen{
    String color;
    int tip;



    void changeColor(String newColor){
        color = newColor;
    }
    void changeTip(int newTip){
        tip = newTip;
    }
}

class Student{
    String name;
    int age;
    float percentage;

    void calculatePercentage(int phy, int che, int math){
        percentage = (phy + che + math) / 3 ;
    }
}

