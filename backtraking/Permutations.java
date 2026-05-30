public class Permutations {
    //finding number of permutations of string  from a sting
    public static void findPermutations(String str,String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }

        //recursion
        for(int i =0;i<str.length();i++){
            char curr = str.charAt(i);//select the charecter and include in answer and remove form string
            String newstr = str.substring(0,i) + str.substring(i+1,str.length()); //remove the charecter from actual string
            findPermutations(newstr, ans+curr );
 


        }
    }
    public static void main(String[] args) {
        findPermutations("abc","");
    }
}
// abc
// acb
// bac
// bca
// cab
// cba