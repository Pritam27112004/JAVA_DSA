public class pallindrome {
    public static boolean isPallindrome(String str){
        // String temp = str;
        String rev="";
        for(int i =str.length()-1;i>=0;i--){
            rev = rev+ str.charAt(i);
        }
       return str.equals(rev);


    }
    public static boolean isPallindromeOptimized(String str){
        int left = 0;
        int right = str.length()-1;
        while(left<right){
            if(str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    public static boolean isPallindrome2(String str){
        for(int i =0;i<str.length()/2;i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i)){
                return false;
            }
        }
        return true;
    }
    
        
    public static void main(String[] args) {
        String str = "rapecar";
        System.out.print(isPallindrome2(str));

    }
}
