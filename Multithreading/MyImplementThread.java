class MyThread implements Runnable{
    public void run(){
        System.out.println("the thread is running");
    }
}
class MyImplementThread{
    public static void main(String args[]){
        Thread t1 = new Thread(new MyThread()); //the thread is running
        t1.start();
    }
}