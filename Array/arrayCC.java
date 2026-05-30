//creating array
// public class arrayCC {
//     public static void main(String[] args) {
//        //creating array 
//        int  marks[] = new int[50];
//        //other process of creating array
//        int numbers[] = {2,3,4,5};
//        String fruits[] = {"apple" , "mango" , "papaya"};
//        char alpha[] = {'a','g','t'};
       
//     }
// }

//taking input in arrray
// import java.util.*;
// public class arrayCC {
//     public static void main(String[] args) {
//      int marks[] = new int[100];
//      System.out.print("length of arrray : "+marks.length);//100
    //  Scanner sc = new Scanner(System.in);
    //  marks[0] = sc.nextInt();//phy
    //  marks[1] = sc.nextInt();//che
    //  marks[2] = sc.nextInt();//math
    //  System.out.println("physics : "+marks[0]);
    //  System.out.println("chemistry : "+marks[1]);
    //  System.out.println("maths : "+marks[2]);

    //  //updating marks
    //  marks[1]= 100;
    //  System.out.println("chemistry : "+marks[1]);
    //  marks[0] = marks[0] + 1;
//     }
// }


//passing arrays as argment in function
import java.util.*;
public class arrayCC{
    public static void update(int marks[],int nonChangeble){
        nonChangeble = 10;
        for(int i = 0;i<marks.length;i++){
            marks[i] = marks[i] + 1;
        }
    }
    public static void main(String[] args) {
        int marks[] = {99,98,97};
        int nonChangeble = 5;
        update(marks,nonChangeble);
        //printing our marks
        for(int i = 0;i<marks.length;i++){
            System.out.println("marks of student : "+marks[i]);
// marks of student : 100----array call by reference
// marks of student : 99
// marks of student : 98
        }
        System.out.println(nonChangeble);//5 -- int variable call by value

    }
}