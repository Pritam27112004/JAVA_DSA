class myThread extends Thread{
    public void run(){
        System.out.println("The thread is running");
    }
}
class MyExtendThread{
    public static void main(String args[]){
       myThread thread = new myThread();
       thread.start(); //he thread is running
    }
}