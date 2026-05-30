public class largestString {
    public static void main(String[] args) {
        // String s1 = "apple";
        // String s2 = "banana";
        // String s3 = "mango";
        // System.out.print(s1.compareTo(s2));//-1
        String str[] = {"apple", "banana", "mango"};
        String largest = str[0];
        for(int i =1;i<str.length;i++){
            if(largest.compareTo(str[i])<0){
                largest = str[i];
            }

        }
        System.out.println("Largest string is: " + largest);//mango
    }
}