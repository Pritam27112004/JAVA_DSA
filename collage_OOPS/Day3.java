//instance vs static method

class Day3{
    void m1(){
       System.out.println("instance method");
    }
    static void m2(){
        System.out.println("static method");
    }
    public static void main(String args[]){
        Day3 dd = new Day3();
        dd.m1(); //instance method
        Day3.m2(); //static method
        dd.m2(); //static method
        Day3.m1(); // non-static method m1() cannot be referenced from a static context
    }
}