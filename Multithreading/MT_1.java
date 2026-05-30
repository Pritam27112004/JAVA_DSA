// //the issue
// class MT_1{
//     public static void main(String args[]){
//        //if i declare multiple for loop then the order is
//        //first 1st for loop will execute then 2nd one
//        for(int i = 0;i<5;i++){
//          System.out.println("Hello");
//        }
//        for(int i = 0;i<5;i++){
//          System.out.println("World");
//        }
// // Hello
// // Hello
// // Hello
// // Hello
// // Hello
// // World
// // World
// // World
// // World
// // World
//     }
// }


//what is both the task is long and i need the 2nd task to execute fast even if 1st task is taking time
//use multithreding , both the task will be executed with 2 seperate threads and will be executed simultaniously

class Hel extends Thread{
    public void run(){
        for(int i = 0;i<5;i++){
        System.out.println("Hello");
        }
    }
}
class MT_1{
    public static void main(String args[]){
        Hel t1 = new Hel();
        t1.start();
        for(int i = 0;i<5;i++){
            System.out.println("World");
        }
    }
}

// World
// World
// World
// World
// World
// Hello
// Hello
// Hello
// Hello
// Hello

//here both the task is running simultaniously
