public class removeDuplicateInString {
    public static void removeDuplicate(String str, int idx, StringBuilder newStr, boolean map[]){
       //base case -- when we will reach upto string leangth
       if(idx == str.length() ){
        System.out.print(newStr);
        return ;
       }
       //lets do main job---extract each charecter and check weather its present in the string or not
       //extracting the charecter
       char currentCharecter = str.charAt(idx);
       //checking weather the charecter is present in the map or not
       if(map[currentCharecter - 'a']== true){
        //duplicate
        //for this case we leave and call for next index 
        removeDuplicate(str,idx+1,newStr,map);
       }else{
        //if the charecter is not duplicat--add to new string
        map[currentCharecter-'a']=true;//--updating the array
        newStr.append(currentCharecter);//appending the charecter
        //calling the function
        removeDuplicate(str,idx+1,newStr,map);

       }

    }
    public static void main(String[] args) {
        String str = "apnacollage";
        removeDuplicate(str,0,new StringBuilder(""),new boolean[26]);//apncolge
    }
}