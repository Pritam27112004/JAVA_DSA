//throw and throws keyword
// 1. throw: Used to explicitly throw a single exception.
//  We use throw when something goes wrong (or “shouldn’t happen”) and we want to stop normal flow and hand control to exception handling.
class Exp3{
    public static void age(int age){
        if(age<18){
            throw new ArithmeticException("Age must be more than 18");
        }
    }
    public static void main(String args[]){
       age(15);
    }
}

// Exception in thread "main" java.lang.ArithmeticException: Age must be more than 18
