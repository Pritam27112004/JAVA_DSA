import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
class WR{
    public static void main(String args[]){
        try{
            File obj = new File("myfile.txt");
            if(obj.createNewFile()){
                System.out.println("new file creatd "+obj.getName());
            }else{
                System.out.println("File already exist");
            }
            FileWriter writer = new FileWriter("myfile.txt");
            writer.write("HIII");
            writer.write("I am Pritam Paul");
            writer.close();
            System.out.println("Written in file");
        }catch(IOException e){
            System.out.println("An error has occured");
            e.printStackTrace();
        }
    }
}