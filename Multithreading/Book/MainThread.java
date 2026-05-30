//working with current thread(main thread) 
class MainThread{
    public static void main(String args[]){
        Thread t = Thread.currentThread(); //storng the reference of current thread(main) to t
        System.out.println(t.getName()); //main
        System.out.println(t); //Thread[#3,main,5,main]
        t.setName("child thread");
        System.out.println(t.getName()); //child thread
        System.out.println(t); //Thread[#3,child thread,5,main] //#3 → Unique ID assigned to the thread by the JVM
        try{
            for(int i = 0;i<5;i++){
                System.out.println(i);
                Thread.sleep(1000); //printing i with 1second delay
            }
            }catch(InterruptedException e){
                System.out.println(e.getMessage());
            }
        
    }
}