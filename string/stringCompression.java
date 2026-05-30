public class stringCompression {
    public static String compress(String str){
       String newStr = "";
       for(int i =0;i<str.length();i++){
        Integer count = 1;//as after the loop we will be converting
        //the count value to string thats 
        //why i am using Integer class instead int
        while(i <str.length()-1 && str.charAt(i)==str.charAt(i+1)){ //i am using i<str.length()-1 as
        //i am compairing with i+1;
        count++;
        i++;

        }
        //now adding the element-first adding the char then number of occurance
        newStr = newStr+str.charAt(i);
        if(count>1){
            newStr+=count.toString(); 
        }

       }
       return newStr;
    }
    //using string builder
    public static String compressUsingSB(String str){
        
    }
    public static void main(String[] args) {
        String str = "aaabbcccdd";
        System.out.print(compress(str));// a3b2c3d2


    }
}