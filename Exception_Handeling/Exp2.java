//finally block
// The finally block always executed whether an exception is thrown or not. 
// The finally is used for closing resources like db connections, open files and network connections, It is used after a try-catch block to execute code that must run.

class Exp2{
    public static void main(String args[]){
        int[] exp = {1,2,3,4,5};
        try{
             System.out.println(exp[5]);
        }catch(ArrayIndexOutOfBoundsException e){
             System.out.println(e);
        }
        finally{
             System.out.println("This block always executes.");
        }
        System.out.println("progrss continue......");
    }
}

// java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
// This block always executes.
// progrss continue......

