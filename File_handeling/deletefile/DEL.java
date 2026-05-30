import java.util.*;
import java.io.File;
import java.io.IOException;
class DEL{
    public static void main(String args[]){
        try{
            File obj = new File("mm.txt");
            if(obj.createNewFile()){
                System.out.println("file created "+obj.getName());

            }else{
                System.out.println("File already exist");
            }
            if(obj.delete()){
                System.out.println("File deleted named "+obj.getName());
            }else{
                System.out.println("An error has occured");
            }
        }catch(IOException e){
            e.printStackTrace();

        }
    }
}
