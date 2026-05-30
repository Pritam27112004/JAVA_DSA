class gettersAndSetters{
    public static void main(String args[]){
        Pen p1 = new Pen();
       // System.out.println(p1.color); //color has private access in Pen    
       p1.setColor("Blue");
        System.out.println(p1.getColor());//Blue //using getter to access private variable
        p1.setTip(5);
        System.out.println(p1.getTip()); //5
    }
}

class Pen{
    private String color;
    private int tip;

    void setColor(String newColor){
        // color = newColor;
        this.color = newColor;
    }
    void setTip(int newTip){
        this.tip = newTip;
    }
    String getColor(){
        return this.color;
    }
    int getTip(){
        return this.tip;
    }
}