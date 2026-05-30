import java.util.*;
class Qs{
    //1. Write a program to print all the Armstrong numbers between 200 to 400.
   
    public static boolean checkArm(int n){
        int p = n;
        int l = String.valueOf(Math.abs(n)).length();
        int sum = 0;
        while(p>0){
           int r = p%10;
           p = p /10;
           sum = sum +  (int)(Math.pow(r,l));

        }
        return (sum==n);
    }
    public static void Armstrong(int x1,int x2){
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = x1;i<=x2;i++){
            if(checkArm(i)) arr.add(i);
        }
        System.out.println(arr);

    }
    //2. Write a program to reverse an array input.(take user defined input)
    public static void reverseArr(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of the array");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the array element");
        for(int i = n-1;i>=0;i--){
            System.out.println("enter element at index "+ (n-i-1));
           arr[i] = sc.nextInt();
        }
        System.out.println("printing the array");
        for(int j = 0;j<n;j++){
            System.out.print(arr[j]+" ");
        }
    }
    //3. Write a program to reverse and palindrome string (take user defined input)
    public static void revStr(){
        System.out.println("enter the string");
        Scanner sc = new Scanner(System.in);
        String pp = sc.nextLine();
        System.out.println("you entered string "+pp);
        StringBuffer s = new StringBuffer();
        for(int i = pp.length()-1;i>=0;i--){
            s.append(pp.charAt(i));
        }
        String rev = s.toString();
        System.out.println("the reversed string is "+rev);
    }
    //Write a program to find maximum and minimum of an array.
    public static void maxMin(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the array length");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter the array elements ");
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println("max = "+arr[n-1]+" min = "+arr[0]);

    }
    //5. Write a program to find occurrence of a character in a 50 word string.
    public static void occ(){
        String  pp = "aaaabbbjfksfnjdbfhsfjvjsgbjdfbvjhdihvkdnk";
        System.out.println("Enter the character");
        Scanner sc = new Scanner(System.in);
        char p =  sc.next().charAt(0);
        for(int i = 0;i<pp.length();i++){
            if(pp.charAt(i)==p){
               System.out.println("found"); return;
            }
        }
        System.out.println("not found");
    }
    //6. Write a java program to swap two string variables without third or temp variable.
    public static void swap(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter string");
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        int n1 = s1.length();
        int n2 = s2.length();
        s1 = s1.concat(s2); //concat() returns new string
        s2 = s1.substring(0,n1+1);
        s1 = s1.substring(n1);
        System.out.println(s1);

        

    }
    public static void main(String args[]){
       Armstrong(200,400); //qs1
       //reverseArr(); //Qs2
      //revStr(); //qs3
      //maxMin();
      //occ();
      swap();
      
    }
}