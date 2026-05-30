public class subArrray {
    public static void findSubString(String str,String ans,int i){
        //str = collecction of char/main strng
        //ans = sub string printed
        //i = which string you are asking first 
        //base case -- when we run out of charecter then print the answer
        if(i==str.length()){
            if(ans.length()==0){
                System.out.println("null");
            }else{
            System.out.println(ans);
            }
            return ; 
}
        //recursion
        //yes choice--add to the string and move ahed to next char
        findSubString(str,ans+str.charAt(i),i+1);

        //no choice --- leave the char move to next char
        findSubString(str,ans,i+1);
// abc
// ab
// ac
// a
// bc
// b
// c
//null
}
    public static void main(String[] args) {
        findSubString("abc","",0);
    }
}
