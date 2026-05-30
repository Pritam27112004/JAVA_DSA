public class subString {
    public static String subStringPrint(String str,int startingIndex,int endingInde){
       String subStr ="";
       for(int i = startingIndex;i<endingInde;i++){
        subStr+= str.charAt(i);
       }
     return subStr;
    }
    public static void main(String[] args) {
       String str = "HelloWorld";
       //System.out.println(subStringPrint(str,0,4));
    //java inbuild
    System.out.print(str.substring(0,4));
    }
}