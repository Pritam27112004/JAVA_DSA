// public class OneGenericPrint{
//     //generic method for printing any data type
//      <T> void prin(T t){  //<T> --- type
//         System.out.println(t);
//     }
//     public static void main(String[] args) {
//         OneGenericPrint obj = new OneGenericPrint();
//         obj.prin(10);
//         obj.prin("hello"); //hello
//         obj.prin(0.3322); //0.3322

//     }
// }


public class OneGenericPrint{
    //generic method for printing any data type
     static <T> void prin(T t){  //<T> --- type
        System.out.print(t + "/");
        System.out.print(t.getClass() +"/" +  t.getClass().getName());
        System.out.println();

    }
    public static void main(String[] args) {
        
        prin(10);//10/class java.lang.Integer/java.lang.Integer
        prin("hello"); //hello/class java.lang.String/java.lang.String
        prin(0.3322); //0.3322/class java.lang.Double/java.lang.Double 

    }
}