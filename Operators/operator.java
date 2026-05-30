public class operator {
    public static void main(String[] args) {
        //unary operator >> preincrement
        // int a = 10;
        // int b = ++a;
        // System.out.println(a);//11
        // System.out.println(b); //11
        //unary operator >> postincrement
        // int c = 10;
        // int d = c++;
        // System.out.println(c);//11
        // System.out.println(d); //10
        //pre-decrement
        int a = 10;
        int b = --a;
        System.out.println(a); //9
        System.out.println(b); //9
        //post-decrement
        int c = 10;
        int d = c--;
        System.out.println(c); //9
        System.out.println(d); //10
    }
}