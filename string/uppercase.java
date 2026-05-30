public class uppercase {
    public static String toUpperCase(String str){
        StringBuilder sb = new StringBuilder("");
        // convert first character to uppercase
        char ch = Character.toUpperCase(str.charAt(0));//coverting uppercase ,the first charecter of entire string
        sb.append(ch); //appending to sb
        for(int i = 1; i < str.length(); i++){
            if(str.charAt(i) == ' ' && i < str.length() - 1){ //if the charecter is space 
            //then the first charecter of next word need to converted to uppercase
                sb.append(str.charAt(i)); //appending space to the sb
                i++; //increasing the index to the first charecter of next word
                sb.append(Character.toUpperCase(str.charAt(i))); //converting it to upper case
                //and appending to sb
            } else {
                sb.append(str.charAt(i));//if the charecter is not space then just append it to sb
            }
        }
        return sb.toString(); //converting sb to String
    }
    public static void main(String[] args) {
        String str = "hi, i am pritam";
        System.out.println(toUpperCase(str));//Hi, I Am Pritam 
    }
}
