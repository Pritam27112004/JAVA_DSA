//methods with variable list of parameters --- passing lot of parameters to one method --- varargs method

public class Four {
    //1.vararges using array
    static void varargesArray(int v[]){
        for(int x : v){
           System.out.print(x+" "); //1 2 3 4 
        }
    }
    //2.vararges using ellipsis
    static void varargesEllipsis(int... v){
        for(int x : v){
            System.out.print(x+" "); //1 2 3 4
        }
    }
    //3. varges using objects 
    static void varargesObjects(Object... v){
         for(Object o : v){
           System.out.print(o+" ");
         }
    }       
    public static void main(String[] args) {
        int p[] = {1,2,3,4};
        varargesArray(p);
        varargesEllipsis(p);
        varargesObjects(1,2,3,4); //1 2 3 4
        varargesObjects("hello",2.3,44); //hello 2.3 44 
    }
}