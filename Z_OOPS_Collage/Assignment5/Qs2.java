// [2]Write a program to call the base class constructor from the derived class
// constructor using super keyword.

import java.util.*;
 class BankAccount{
     int ifcNo;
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
    public void getVal(){
        System.out.println("user : "+this.user+" ifc : "+this.ifcNo);
    }
}
class Qs2{
    public static void main(String args[]){
      Account bc = new Account(21,"Pritam");
      bc.getVal();

    }
}