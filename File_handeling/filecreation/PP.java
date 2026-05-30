import java.io.File;
import java.io.IOException;
class PP{
    public static void main(String args[]){
        try{
             File obj = new File("myfile.txt"); //create a new file in the memory
             //create new file which we can see in our working directory
            if(obj.createNewFile()){
                  System.out.println("File created"+obj.getName()); //File createdmyfile.txt
            }else{
                System.out.println("File already exsisted");
            }
        
        }
        catch(IOException e){
           System.out.println("An error has occured");
           e.printStackTrace();
        }
       
    }
}