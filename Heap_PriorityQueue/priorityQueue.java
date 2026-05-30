// import java.util.PriorityQueue;
// import java.util.*;
// public class priorityQueue{
//     public static void main(String args[]){
//         //implementing priority queue using JCF
//         // PriorityQueue<Integer> pq = new PriorityQueue<>();
//         // pq.add(2); //O(logn)
//         // pq.add(4);
//         // pq.add(1);
//         // pq.add(99);
//         // while(!pq.isEmpty()){
//         //     System.out.print(pq.peek()+" "); //O(1)
//         //     //1 2 4 99 
//         //     pq.remove();//O(logn)
//         // }

//         //sorting in reverse order / giving prority ty high value element
//         PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
//         pq.add(2); //O(logn)
//         pq.add(4);
//         pq.add(1);
//         pq.add(99);
//         while(!pq.isEmpty()){
//             System.out.print(pq.peek()+" "); //O(1)
//             //99 4 2 1 
//             pq.remove();//O(logn)
//         }

//     }
// }

//adding  objects in priority queue and sorting each object on the basis of rank
import java.util.PriorityQueue;
import java.util.*;
public class priorityQueue{
    static class Student implements Comparable<Student>{
        String name;
        int rank;
        public Student(String name,int rank){
            this.name = name;
            this.rank = rank;
        }
        @Override
        public int compareTo(Student s2){
            return this.rank - s2.rank;
        }
    }
    public static void main(String args[]){
       PriorityQueue<Student> pq = new PriorityQueue<>();
       pq.add(new Student("Pritam",1));
       pq.add(new Student("Vivek",18));
       pq.add(new Student("cham",3));
       pq.add(new Student("Rahul",5));
       while(!pq.isEmpty()){
         System.out.println(pq.peek().name +" -> " + pq.peek().rank);
         pq.remove();
         //the objects are sorted on the basis of rank
        //  Pritam -> 1
        //  cham -> 3
        //  Rahul -> 5
        //  Vivek -> 18
       }
    }
}