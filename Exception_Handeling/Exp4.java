//Nested try-catch
class Exp4{
    public static void main(String args[]){
        try{
            System.out.println("Outer try block");
            try{
                int a = 10/0;
            }catch(ArithmeticException e){
                System.out.println(e);
            }
            String str = null;
            System.out.println(str.length());
        }catch(NullPointerException e){
            System.out.println(e);
        }
    }
}

// Outer try block
// java.lang.ArithmeticException: / by zero
// java.lang.NullPointerException: Cannot invoke "String.length()" because "<local1>" is null


//handeling multiple exception
// try {
    
//     // Code that may throw an exception
    
// } catch (ArithmeticException e) {
    
//     // Code to handle the exception
    
// } catch(ArrayIndexOutOfBoundsException e){
    
//     // Code to handle the another exception
    
// }catch(NumberFormatException e){
    
//      // Code to handle the another exception
// }