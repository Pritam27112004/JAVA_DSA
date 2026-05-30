
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
class RRD{
    public static void main(String args[]){
        try{
            //creating file
            File obj = new File("my.txt");
            if(obj.createNewFile()){
                System.out.println("File is created "+obj.getName());
            }else{
                System.out.println("File already exist");
            }

            //writing in the file
            FileWriter writer = new FileWriter("my.txt");
            writer.write("hiiii\n");
            writer.write("Pritam Paul");
            System.out.println("written in the file");
            writer.close();
            
            //reading file
            Scanner Reader = new Scanner(obj);
            while(Reader.hasNextLine()){
                String data = Reader.nextLine();
                System.out.println(data);
            }
            Reader.close();
        }catch(IOException e){
            System.out.println("An error has occured");
            e.printStackTrace();
        }
    }
}