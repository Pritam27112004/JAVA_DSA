class AcessModifiers{
    public static void main(String args[]){
Bankaccount b = new Bankaccount(); //creating an object of bank account called b
b.username = "pritam"; //username can be acessesd anywhere as its public
System.out.println(b.username);
//b.password = "1234"; //it will show error(password has private access in Bankaccount) as 
//we cant acess private variable outside the class 
  ////now we can change the password using a function
  b.changePassword("12345");//we cant acess password only we 
  //can change it using function
  System.out.println(b.password);//password has private access in Bankaccount

    }
    
}
//crteating a class of bank account
class Bankaccount{
    public String username; //can be acessed anywhere
    private String password; //can be acessed within class but cant outside
    //lets create a function to change pasword

    public void changePassword(String pass){
        password = pass;
    }

}