// [1]Write a JAVA program apply the concept of method overriding, consider the
// case where Bank is a class that provides functionality to get the rate of
// interest. The rate of interest varies according to bank are, SBI, PNB and
// Bank of Baroda banks could provide 9%, 10%, and 11% rate of interest.
class Bank{
    int intrestRate;
    
    public void setIntrest(){
       this.intrestRate = 0;
    }
    public int getIntrest(){
        return this.intrestRate;
    }
}
class SBI extends Bank{
    @Override
    public void setIntrest(){
        this.intrestRate = 9;
    }
}
class PNB extends Bank{
    @Override
    public void setIntrest(){
        this.intrestRate = 10;
    }
}
class BOB extends Bank{
    @Override
    public void setIntrest(){
        this.intrestRate = 11;
    }
}

class QS1{
    public static void main(String args[]){
       SBI s = new SBI();
       s.setIntrest();
       System.out.println("The intrest rate for SBI is : " + s.getIntrest());
       PNB s2 = new PNB();
       s2.setIntrest();
       System.out.println("The intrest rate for PNB is : " + s2.getIntrest());
       BOB s3 = new BOB();
       s3.setIntrest();
       System.out.println("The intrest rate for BOB is : " + s3.getIntrest());
    }
}