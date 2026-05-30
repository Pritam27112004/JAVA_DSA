//Write a program to work with user defined exceptions.
class AgeException extends Exception{
    public AgeException(String msg){
        super(msg);
    }
}
class Qs2{
    public static void main(String args[]){
        int age = 15;
        try{
            if(age<18){
                throw new AgeException("you are not eligible to vote");
            }else{
                System.out.println("you are eligible to vote");
            }
        }catch(AgeException e){
            System.out.println("An user defined exception has occured : "+e.getMessage());
        }
    }
}