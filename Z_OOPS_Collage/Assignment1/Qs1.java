import java.util.*;
class Qs1{
    public static void Question1(){
        float p;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the float value");
        p = sc.nextFloat();
        System.out.println("teh float value is "+p);
    }
    public static void Question2(){
        System.out.println("printing numbers ranging from 1 to 5");
        int i = 1;
        while(i<=5){
            System.out.println(i);
            i++;
        }
    }
    public static void Question3(){
        System.out.println("printing numbers ranging from 1 to 5");
        int i = 1;
        do{
            System.out.println(i);
            i++;
        }while(i<=5);
    }
    public static void Question4(){
        for(int i = 1;i<=5;i++){
            for(int j = 1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
    public static void Question5(){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of rows");
        int row = sc.nextInt();
        int dp[][] = new int[row][];
        for(int i = 0;i<row;i++){
           System.out.println("Enter number of columns for row " + i);
           int k = sc.nextInt();
           dp[i] = new int[k];
           System.out.println("enter the elements ");
           for(int j = 0;j<k;j++){
              dp[i][j] = sc.nextInt();
           }
        }
        System.out.println("printing the elements");
        for(int i = 0;i<row;i++){
            for(int j = 0;j<dp[i].length;j++){
                System.out.print(dp[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void Question6(){
        System.out.println("enter number of matrix");
        Scanner sc = new Scanner(System.in);
        int matrix_no = sc.nextInt();
        System.out.println("enter number of rows ");
        int row = sc.nextInt();
        System.out.println("enter number of cols ");
        int col = sc.nextInt();
        int arr[][][] = new int[matrix_no][row][col];
        for(int i = 0;i<matrix_no;i++){
            System.out.println("enter elements of matrix "+i);
            for(int j = 0;j<row;j++){
                System.out.println("enter elements of row "+j);
                for(int k = 0;k<col;k++){
                    arr[i][j][k] = sc.nextInt();
                }
            }
        }
        System.out.println("printing the matrices");
        for(int i = 0;i<matrix_no;i++){
            System.out.println("matrix "+i);
            for(int j = 0;j<row;j++){
                for(int k = 0;k<col;k++){
                    System.out.print(arr[i][j][k]+" ");
                }
                System.out.println();
            }
        }
    }
    public static void Question7(){
        //various string methods
        //1.string length
        System.out.println("hello".length());
        //2.charAt()
        System.out.println("hello".charAt(0));
        //3.contains()
        System.out.println("hello".contains("hell"));
        //4.indexof()/lastIndexof()
         System.out.println("hello".indexOf("l"));
          System.out.println("hello".lastIndexOf("l"));
        //5.startsWith()/endsWith()
        System.out.println("hello".startsWith("hell"));
         System.out.println("hello".endsWith("o"));
         //6.substring();
          System.out.println("hello".substring(2));
           System.out.println("hello".substring(2,3));
           //7.split();
            System.out.println("a,b,c".split(","));
            //8.replace()
             System.out.println("hello".replace("h","l"));
             //9.toUpperCase()//toLowerCase()
              System.out.println("hello".toUpperCase());
               System.out.println("hello".toLowerCase());
               //10.trim()
                System.out.println("  hello".trim());
                //11.equals()
                 System.out.println("hello".equals("hell"));
                  System.out.println("hello".equalsIgnoreCase("hell"));
                  //12.compareTo
                   System.out.println("hello".compareTo("hell"));
                   //13.valueOf()
                   String s = String.valueOf(10);
                   System.out.println(s);
                  // 14.toCharArray()
                  char arr[] = "hello".toCharArray();
                  //15.isEmpty();
                   System.out.println("".isEmpty());
                    System.out.println("   ".isBlank());
                    //16.concat()
                    System.out.println("hello".concat("world"));
                    //17.join()
                    String sj = String.join("pp","26","99");
                    System.out.println(sj);
                    //18.format()
                    String sf = String.format("Name : %s , Age : %d","Pritam",20);
                    System.out.println(sf);
                    //19.matches() , replaceAll
                    System.out.println("123".matches("\\d+"));
                    System.out.println("abc123".replaceAll("\\d+",""));
                    //20.mutable string -- string builder
                    StringBuilder sb = new StringBuilder();
                    sb.append("Hello ");
                    sb.append("World");
                    System.out.println(sb);


    }

    public static void Question8(){
        //write a program to sort a string array
        String StringArr[] = {"Apple","Cow","Ball","apple","Joybaba"};
        Arrays.sort(StringArr);
        for(int i = 0;i<StringArr.length;i++){
            System.out.print(StringArr[i]);
        }

    }
    public static void main(String args[]){
        //Question1();
        //Question2();
        //Question3();
        //Question4();
         Question5();
        //Question6();
        //Question7();
        //Question8();
    }
}