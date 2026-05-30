//1) Write a program to check visibility of private variables in case of
//inherited classes.
import java.util.*;
 class BankAccount{
    private int ifcNo;
    String user;
    public BankAccount(int ifcNo,String user){
       this.ifcNo = ifcNo;
       this.user = user;
    }
}

class Account extends BankAccount{
    public Account(int ifcNo,String user){
        super(ifcNo,user);
    }
}

class Qs1{
    public static void main(String args[]){
         Account pp = new Account(123,"pritam");
         System.out.println(pp.user); //pritam;
         System.out.println(pp.ifcNo); //ifcNo has private access in BankAccount
    }
}