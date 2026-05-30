public class binarryString {
    public static void printBinarryStings(int n,int lastPlace,String str ){
        //base case 
        if(n==0){
            System.out.println(str); //return empty string
            return ;
        }
        
        //doing the job
        //check the last place
        // if(lastPlace==0){//for last place zero we can append 0 or 1
            
        //     //now calling the function--if we append 0 then last place has become 0 and vice versa
        //     printBinarryStings( n-1 , 0 , str.append("0") );
        //     printBinarryStings( n-1 , 1 , str.append("1"));
        // }else{//for last place 1 we only can append 0 and new last place will become 0
        //     printBinarryStings(n-1 , 0 , str.append("0"))
        // }

        //shorting the code
        printBinarryStings( n-1 , 0, str+"0");
        if(lastPlace == 0){
            printBinarryStings( n-1 , 1, str+"1");
      }
    }
    public static void main(String[] args) {
        printBinarryStings(3,0,"" );
    }
}