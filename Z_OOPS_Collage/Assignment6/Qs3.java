// Write a program to create a user defined exception to check
// correctness of mobile number and also handle that using try, catch.
// For correctness of mobile number consider length is 10 and that of
// numeric only. Take user input to validate that.

import java.util.*;
class MobileNoValidityException extends Exception{
    MobileNoValidityException(String msg){
        super(msg);
    }
}
class Qs3{
    public static boolean checkValidity(int m){
        int s = 0;
        while(m>0){
            m = m/10;
            s++;
        }
        System.out.println(s);
        return s == 10;
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter yout mobile number");
        int mobileNo = sc.nextInt();
        checkValidity(mobileNo);
        try{
            if(!checkValidity(mobileNo)){
                throw new MobileNoValidityException("your mobile number is not valid , it dosent contains exact 10 digits");
            }else{
                System.out.println("you entered : "+mobileNo);
            }

        }catch(MobileNoValidityException e){
             System.out.println("An user exception occured : " + e.getMessage());
        }

    }
}