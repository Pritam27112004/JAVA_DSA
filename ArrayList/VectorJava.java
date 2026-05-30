import java.util.*;
class VectorJava{
    public static void main(String args[]){
        Vector<Integer> v = new Vector<>();
        v.add(19);
        v.add(12);
        v.add(17);
        v.remove(0);
        System.out.println(v);
    }
}


// | Feature       | Array               | ArrayList          | Vector                |
// | ------------- | ------------------- | ------------------ | --------------------- |
// | Package       | Core Java           | `java.util`        | `java.util`           |
// | Size          | Fixed               | Dynamic            | Dynamic               |
// | Thread Safety | No                  | No                 | Yes (synchronized)    |
// | Performance   | Fast                | Faster than Vector | Slower than ArrayList |
// | Stores        | Primitive + Objects | Objects only       | Objects only          |
// | Resizing      | Not possible        | Automatic          | Automatic             |
// | Introduced    | Java 1.0            | Java 1.2           | Java 1.0              |






// How Thread Safety Works in Vector (with Comparison to ArrayList)

// The main difference is that Vector is synchronized while ArrayList is not.

// Vector: Every method (like add(), remove(), get()) is synchronized internally. Only one thread can access it at a time.

// ArrayList: Methods are not synchronized, so multiple threads can access it simultaneously, which may cause data inconsistency.

// Example: ArrayList (Not Thread-Safe)
// import java.util.ArrayList;

// class TestArrayList {
//     public static void main(String[] args) throws InterruptedException {

//         ArrayList<Integer> list = new ArrayList<>();

//         Thread t1 = new Thread(() -> {
//             for(int i = 0; i < 1000; i++) {
//                 list.add(i);
//             }
//         });

//         Thread t2 = new Thread(() -> {
//             for(int i = 1000; i < 2000; i++) {
//                 list.add(i);
//             }
//         });

//         t1.start();
//         t2.start();

//         t1.join();
//         t2.join();

//         System.out.println("Size: " + list.size());
//     }
// }
// What Can Happen

// Expected size:

// 2000

// But sometimes it may print:

// 1987
// 1995
// 1999

// Because two threads modify the list simultaneously, causing a race condition.

// Example: Vector (Thread-Safe)
// import java.util.Vector;

// class TestVector {
//     public static void main(String[] args) throws InterruptedException {

//         Vector<Integer> list = new Vector<>();

//         Thread t1 = new Thread(() -> {
//             for(int i = 0; i < 1000; i++) {
//                 list.add(i);
//             }
//         });

//         Thread t2 = new Thread(() -> {
//             for(int i = 1000; i < 2000; i++) {
//                 list.add(i);
//             }
//         });

//         t1.start();
//         t2.start();

//         t1.join();
//         t2.join();

//         System.out.println("Size: " + list.size());
//     }
// }
// Output
// Size: 2000

// This happens because Vector methods are synchronized internally.

// Internally it looks like this:

// public synchronized boolean add(E e) {
//     ...
// }

// The keyword synchronized ensures that only one thread can execute the method at a time.

// Internal Working (Simplified)
// ArrayList
// Thread 1 -> add element
// Thread 2 -> add element
// Both run simultaneously
// Possible data corruption
// Vector
// Thread 1 -> enters add()
// Thread 2 -> waits
// Thread 1 finishes
// Thread 2 executes

// So operations happen one-by-one safely.