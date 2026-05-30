import java.util.*;
public class strr {
    public static void printString(String str){
       for(int i =0;i<str.length();i++){
        System.out.println(str.charAt(i));
       }
    }
    public static void printVowels(String str){
        for(int i =0;i<str.length();i++){
            //printing only the vowels inside the string
            if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i' || str.charAt(i)=='o' || str.charAt(i)=='u'){
        System.out.println(str.charAt(i));}
       }

    }
    public static void main(String[] args) {
       char arr[]={'a','b','c','d'};
       //declaring string
       String str = "abcd";
       String str2 = new String("xyz");
       //java strings aare immutable
       //taking input of string
        //Scanner sc = new Scanner(System.in);
        // String name ;
        // name = sc.next();//takes only single word
        // System.out.println(name);
        //pritam paul
        //pritam
        // String name2;
        // name2 = sc.nextLine();
        // System.out.println(name2);
        //pritam paul
        //pritam paul
// hi, i am pritam.
// hi, i am pritam.



//functions
// String name = "pritam";//6
// String name2 = "pritam paul";//11
// System.out.print(name2.length());

//concatenation
// String firstName = "Pritam";
// String lastName = "Paul";
// String fullName = firstName + " " + lastName; 
// System.out.println(fullName); //Pritam Paul
// System.out.println(fullName + " is this");//Pritam Paul is this

//finding specific charecter
String name = "Pritam";
//System.out.print(name.charAt(0));//P
printString(name);
// P
// r
// i
// t
// a
// m
printVowels(name);
// i
// a

    }
}